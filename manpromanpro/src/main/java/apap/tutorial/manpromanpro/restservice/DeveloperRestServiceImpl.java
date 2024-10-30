package apap.tutorial.manpromanpro.restservice;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.model.Pekerja;
import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.repository.DeveloperDb;
import apap.tutorial.manpromanpro.repository.ProyekDb;
import apap.tutorial.manpromanpro.restdto.request.AddDeveloperRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.AddPekerjaRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdateDeveloperRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.DeveloperResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.PekerjaResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.ProyekResponseDTO;
import apap.tutorial.manpromanpro.service.DeveloperService;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.ArrayList;
import java.util.HashMap;

@Service
@Transactional
public class DeveloperRestServiceImpl implements DeveloperRestService {
    @Autowired
    DeveloperDb developerDb;

    @Autowired
    ProyekDb proyekDb;

    @Autowired
    DeveloperService developerService;

    @Override
    public DeveloperResponseDTO addDeveloper(AddDeveloperRequestRestDTO developerDTO) {
        Developer developer = new Developer();
        developer.setNama(developerDTO.getNama());
        developer.setAlamat(developerDTO.getAlamat());
        developer.setTanggalBerdiri(developerDTO.getTanggalBerdiri());
        developer.setEmail(developerDTO.getEmail());

        developer.setListProyek(new ArrayList<>());
        if (developerDTO.getListProyek() != null) {
            developerDTO.getListProyek().forEach(idProyek -> {
                Proyek proyek = proyekDb.findById(idProyek).orElse(null);
                if (proyek != null) {
                    // Add the Proyek to the Developer's listProyek
                    developer.getListProyek().add(proyek);
                }
            });
        }

        var newDeveloper = developerDb.save(developer);
        return developerToDeveloperResponseDTO(newDeveloper);
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long id) {
        var developer = developerService.getDeveloperById(id);

        if (developer == null) {
            return null;
        }

        return developerToDeveloperResponseDTO(developer);
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(UpdateDeveloperRequestRestDTO developerDTO) {
        Developer developer = new Developer();

        developer.setId(developerDTO.getId());
        developer.setNama(developerDTO.getNama());
        developer.setAlamat(developerDTO.getAlamat());
        developer.setTanggalBerdiri(developerDTO.getTanggalBerdiri());
        developer.setEmail(developerDTO.getEmail());

        developer.setListProyek(new ArrayList<>());
        if (developerDTO.getListProyek() != null) {
            developerDTO.getListProyek().forEach(idProyek -> {
                Proyek proyek = proyekDb.findById(idProyek).orElse(null);
                if (proyek != null) {
                    // Add the Proyek to the Developer's listProyek
                    developer.getListProyek().add(proyek);
                }
            });
        }

        var newDeveloper = developerDb.save(developer);
        return developerToDeveloperResponseDTO(newDeveloper);
    }

    private DeveloperResponseDTO developerToDeveloperResponseDTO(Developer developer) {
        var developerResponseDTO = new DeveloperResponseDTO();
        developerResponseDTO.setId(developer.getId());
        developerResponseDTO.setNama(developer.getNama());
        developerResponseDTO.setAlamat(developer.getAlamat());
        developerResponseDTO.setEmail(developer.getEmail());
        developerResponseDTO.setTanggalBerdiri(developer.getTanggalBerdiri());
        developerResponseDTO.setCreatedAt(developer.getCreatedAt());
        developerResponseDTO.setUpdatedAt(developer.getUpdatedAt());

        if (developer.getListProyek() != null) {
            var listProyekResponseDTO = new ArrayList<ProyekResponseDTO>();
            developer.getListProyek().forEach(proyek -> {
                var proyekResponseDTO = new ProyekResponseDTO();

                proyekResponseDTO.setId(proyek.getId());
                proyekResponseDTO.setNama(proyek.getNama());
                proyekResponseDTO.setDeskripsi(proyek.getDeskripsi());
                proyekResponseDTO.setTanggalMulai(proyek.getTanggalMulai());
                proyekResponseDTO.setTanggalSelesai(proyek.getTanggalSelesai());
                proyekResponseDTO.setStatus(proyek.getStatus());
                proyekResponseDTO.setCreatedAt(proyek.getCreatedAt());
                proyekResponseDTO.setUpdatedAt(proyek.getUpdatedAt());

                listProyekResponseDTO.add(proyekResponseDTO);
            });

            developerResponseDTO.setListProyek(listProyekResponseDTO);
        }
        return developerResponseDTO;
    }

    @Override
    public boolean deleteDeveloperById(Long id) {
        var developer = developerDb.findById(id);
        
        if (developer.isPresent()) {
            developerDb.delete(developer.get());
            return true;
        } else {
            return false;
        }
    }
    
}