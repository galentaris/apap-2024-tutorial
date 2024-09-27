package apap.tutorial.manpromanpro.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import apap.tutorial.manpromanpro.model.Pekerja;
import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.repository.PekerjaDb;
import jakarta.transaction.Transactional;

@Service
public class PekerjaServiceImpl implements PekerjaService {

    @Autowired
    PekerjaDb pekerjaDb;

    @Override
    public Pekerja addPekerja(Pekerja pekerja) {
        return pekerjaDb.save(pekerja);
    }

    @Override
    public List<Pekerja> getAllPekerja() {
        return pekerjaDb.findAllNotDeleted(Sort.by(Sort.Order.asc("nama").ignoreCase()));
    }

    @Override
    public Pekerja getSpecificPekerja(Long id) {
        return pekerjaDb.findById(id).orElse(null);
    }

    @Override
    public void deleteListPekerja(List<Pekerja> listPekerja) {
        var pekerjaToDelete = new ArrayList<Pekerja>();

        if (listPekerja != null) {
            for (Pekerja pekerja : listPekerja) {
                if (pekerja.getListProyek() == null || pekerja.getListProyek().isEmpty()) {
                    pekerjaToDelete.add(pekerja);
                }
            }
        }

        for (Pekerja pekerja: pekerjaToDelete) {
            System.out.println("tes: " + pekerja.getListProyek().toString());
            if (pekerja.getListProyek().size() != 0) {
                continue;
            }
            pekerja.setDeletedAt(new Date()); 
            pekerjaDb.save(pekerja); 
        }
    }


    

}
