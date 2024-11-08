package apap.tutorial.manpromanpro.restservice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.model.Pekerja;
import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.repository.PekerjaDb;
import apap.tutorial.manpromanpro.repository.ProyekDb;
import apap.tutorial.manpromanpro.restdto.request.AddPekerjaRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.AddProyekRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdatePekerjaRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdateProyekRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.DeveloperResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.PekerjaResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.ProyekResponseDTO;
import apap.tutorial.manpromanpro.service.DeveloperService;
import apap.tutorial.manpromanpro.service.PekerjaService;
import apap.tutorial.manpromanpro.service.ProyekService;

@Service
@Transactional
public class ProyekRestServiceImpl implements ProyekRestService {

    @Autowired
    DeveloperService developerService;

    @Autowired
    ProyekDb proyekDb;

    @Autowired
    PekerjaService pekerjaService;

    @Autowired
    ProyekService proyekService;

    @Override
    public ProyekResponseDTO addProyek(AddProyekRequestRestDTO proyekDTO) {
        Proyek proyek = new Proyek();
        proyek.setNama(proyekDTO.getNama());
        proyek.setDeskripsi(proyekDTO.getDeskripsi());
        proyek.setTanggalMulai(proyekDTO.getTanggalMulai());
        proyek.setTanggalSelesai(proyekDTO.getTanggalSelesai());
        proyek.setStatus(proyekDTO.getStatus());

        // Cari developer berdasarkan ID yang diterima dari JSON
        Developer developer = developerService.getDeveloperById(proyekDTO.getDeveloper());
        proyek.setDeveloper(developer);

        // Lanjutkan dengan logika menambahkan pekerja ke proyek
        List<Pekerja> tempList = new ArrayList<>();
        for (Long pekerjaId : proyekDTO.getListPekerja()) {
            Pekerja pekerja = pekerjaService.getSpecificPekerja(pekerjaId);
            tempList.add(pekerja);
            pekerja.getListProyek().add(proyek);
        }
        proyek.setListPekerja(tempList);

        var newProyek = proyekDb.save(proyek);
        return proyekToProyekResponseDTO(newProyek);
    }

    private ProyekResponseDTO proyekToProyekResponseDTO(Proyek proyek) {
        ProyekResponseDTO responseDTO = new ProyekResponseDTO();
        responseDTO.setId(proyek.getId());
        responseDTO.setNama(proyek.getNama());
        responseDTO.setDeskripsi(proyek.getDeskripsi());
        responseDTO.setTanggalMulai(proyek.getTanggalMulai());
        responseDTO.setTanggalSelesai(proyek.getTanggalSelesai());
        responseDTO.setStatus(proyek.getStatus());
        responseDTO.setUpdatedAt(proyek.getUpdatedAt());
        responseDTO.setCreatedAt(proyek.getCreatedAt());

        DeveloperResponseDTO developerDTO = new DeveloperResponseDTO();
        developerDTO.setId(proyek.getDeveloper().getId());
        developerDTO.setNama(proyek.getDeveloper().getNama());
        developerDTO.setTanggalBerdiri(proyek.getDeveloper().getTanggalBerdiri());
        developerDTO.setEmail(proyek.getDeveloper().getEmail());
        developerDTO.setAlamat(proyek.getDeveloper().getAlamat());
        developerDTO.setCreatedAt(proyek.getDeveloper().getCreatedAt());
        developerDTO.setUpdatedAt(proyek.getDeveloper().getUpdatedAt());
        responseDTO.setDeveloper(developerDTO);

        // Map listPekerja to response DTOs
        List<PekerjaResponseDTO> pekerjaResponseList = new ArrayList<>();
        for (Pekerja pekerja : proyek.getListPekerja()) {
            PekerjaResponseDTO pekerjaDTO = new PekerjaResponseDTO();
            pekerjaDTO.setId(pekerja.getId());
            pekerjaDTO.setNama(pekerja.getNama());
            pekerjaDTO.setUsia(pekerja.getUsia());
            pekerjaDTO.setPekerjaan(pekerja.getPekerjaan());
            pekerjaDTO.setBiografi(pekerja.getBiografi());
            pekerjaDTO.setCreatedAt(pekerja.getCreatedAt());
            pekerjaDTO.setUpdatedAt(pekerja.getUpdatedAt());
            pekerjaResponseList.add(pekerjaDTO);
        }
        responseDTO.setListPekerja(pekerjaResponseList);

        return responseDTO;
    }

    @Override
    public ProyekResponseDTO updateProyekRest(UpdateProyekRequestRestDTO proyekDTO) {
        Proyek proyek = proyekService.getProyekById(proyekDTO.getId());
        if (proyek == null) {
            return null;
        }

        proyek.setId(proyekDTO.getId());
        proyek.setNama(proyekDTO.getNama());
        proyek.setTanggalMulai(proyekDTO.getTanggalMulai());
        proyek.setTanggalSelesai(proyekDTO.getTanggalSelesai());
        proyek.setStatus(proyekDTO.getStatus());

        for (Developer dev : developerService.getAllDeveloper()) {
            if (dev.getId() == proyekDTO.getDeveloper()) {
                proyek.setDeveloper(dev);
            }
        }

        List<Pekerja> tempList = new ArrayList<>();
        for (Long pkj1 : proyekDTO.getListPekerja()) {
            var pkjril = pekerjaService.getSpecificPekerja(pkj1);
            tempList.add(pkjril);

            pkjril.getListProyek().add(proyek);
        }
        proyek.setListPekerja(tempList);

        var updateProyek = proyekDb.save(proyek);
        return proyekToProyekResponseDTO(updateProyek);
    }

    @Override
    public ProyekResponseDTO getProyekById(UUID idProyek) {
        var proyek = proyekService.getProyekById(idProyek);

        if (proyek == null) {
            return null;
        }

        return proyekToProyekResponseDTO(proyek);
    }

    @Override
    public boolean deleteProyekById(UUID id) {
        // Check if the project exists
        var proyek = proyekDb.findById(id);

        if (proyek.isPresent()) {
            // Delete the project if found
            proyekDb.delete(proyek.get());
            return true;
        } else {
            // Project not found
            return false;
        }
    }

    @Override
    public List<ProyekResponseDTO> searchProyekByNama(String nama) {
        List<Proyek> proyekList = proyekDb.findByNamaContainingIgnoreCase(nama);
        List<ProyekResponseDTO> proyekResponseDTOList = new ArrayList<>();

        for (Proyek proyek : proyekList) {
            proyekResponseDTOList.add(proyekToProyekResponseDTO(proyek));
        }

        return proyekResponseDTOList;
    }

    @Override
    public List<ProyekResponseDTO> getAllProyek() {
        List<Proyek> tempProyek = proyekService.getAllProyek();
        List<ProyekResponseDTO> proyekResponseDTOList = new ArrayList<>();

        for (Proyek proyek : tempProyek) {
            proyekResponseDTOList.add(proyekToProyekResponseDTO(proyek));
        }
        return proyekResponseDTOList;

    }
}
