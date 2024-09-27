package apap.tutorial.manpromanpro.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;

import apap.tutorial.manpromanpro.repository.ProyekDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apap.tutorial.manpromanpro.model.Proyek;

@Service
public class ProyekServiceImpl implements ProyekService {
    @Autowired
    ProyekDb proyekDb;

    @Override
    public Proyek addProyek(Proyek proyek) {
        return proyekDb.save(proyek);
    }

    @Override
    public List<Proyek> getAllProyek() {
        return proyekDb.findAll();
    }

    @Override
    public List<Proyek> getAllProyekOrderedByNama() {
        // Mengatur sorting berdasarkan nama proyek secara case-insensitive
        Sort sort = Sort.by(Order.by("nama").ignoreCase());
        return proyekDb.findAllNotDeleted(sort);
    }

    @Override
    public List<Proyek> searchProyekByNamaAndStatus(String nama, String status) {
        Sort sort = Sort.by(Sort.Order.by("nama").ignoreCase());

        if (nama.isEmpty() && status.isEmpty()) {
            return getAllProyekOrderedByNama();
        } else if (!nama.isEmpty() && status.isEmpty()) {
            return proyekDb.findByNamaContainingIgnoreCase(nama, sort);
        } else if (nama.isEmpty() && !status.isEmpty()) {
            return proyekDb.findByStatusContainingIgnoreCase(status, sort);
        } else {
            return proyekDb.findByNamaContainingIgnoreCaseAndStatusContainingIgnoreCase(nama, status, sort);
        }
    }

    @Override
    public Proyek getProyekById(UUID idProyek) {
        for (Proyek proyek : getAllProyek()) {
            if (proyek.getId().equals(idProyek)) {
                return proyek;
            }
        }
        return null;
    }

    @Override
    public Proyek updateProyek(Proyek proyek) {
        Proyek getProyek = getProyekById(proyek.getId());
        if (getProyek != null) {
            getProyek.setNama(proyek.getNama());
            getProyek.setDeskripsi(proyek.getDeskripsi());
            getProyek.setTanggalMulai(proyek.getTanggalMulai());
            getProyek.setTanggalSelesai(proyek.getTanggalSelesai());
            getProyek.setStatus(proyek.getStatus());
            getProyek.setDeveloper(proyek.getDeveloper());
            getProyek.setListPekerja(proyek.getListPekerja());
            proyekDb.save(getProyek);

            return getProyek;
        }

        return null;
    }

    @Override
    public void deleteProyek(Proyek proyek) {
        proyek.setDeletedAt(new Date()); 
        proyekDb.save(proyek); 

    }

}
