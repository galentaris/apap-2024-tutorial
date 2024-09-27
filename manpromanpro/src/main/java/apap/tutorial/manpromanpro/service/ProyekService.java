package apap.tutorial.manpromanpro.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import apap.tutorial.manpromanpro.model.Proyek;

public interface ProyekService {
    Proyek addProyek(Proyek proyek);
    List<Proyek> getAllProyek();
    List<Proyek> getAllProyekOrderedByNama();
    Proyek getProyekById(UUID idProyek);
    Proyek updateProyek(Proyek proyek);
    void deleteProyek(Proyek proyek);
    List<Proyek> searchProyekByNamaAndStatus(String nama, String status);
    
}

