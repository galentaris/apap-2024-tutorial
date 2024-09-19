package apap.tutorial.manpromanpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import apap.tutorial.manpromanpro.model.Proyek;

@Service
public class ProyekServiceImpl implements ProyekService {
    private List<Proyek> listProyek = new ArrayList<Proyek>();

    @Override
    public void createProyek(Proyek proyek) {
        listProyek.add(proyek);
    }

    @Override
    public List<Proyek> getAllProyek() {
        return listProyek;
    }

    @Override
    public Proyek getProyekById(UUID id) {
        for (Proyek i: listProyek) {
            if (i.getId().equals(id)) {
                return i;
            }
        }

        return null;
    }

    @Override
    public void updateProyek(Proyek proyek, String nama, Date tanggalMulai, Date tanggalSelesai, String status, String developer) {
        for (Proyek i: listProyek) {
            if (i.equals(proyek)) {
                i.setNama(nama);
                i.setTanggalMulai(tanggalMulai);
                i.setTanggalSelesai(tanggalSelesai);
                i.setStatus(status);
                i.setDeveloper(developer);
            }
        }
    }

    @Override
    public void deleteProyek(Proyek proyek) {
        listProyek.remove(proyek);
    }

    
}
