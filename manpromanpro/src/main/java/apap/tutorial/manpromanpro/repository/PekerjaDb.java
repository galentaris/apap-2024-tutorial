package apap.tutorial.manpromanpro.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import apap.tutorial.manpromanpro.model.Pekerja;
import apap.tutorial.manpromanpro.model.Proyek;

@Repository
public interface PekerjaDb extends JpaRepository<Pekerja, Long> {
    @Query("SELECT p FROM Pekerja p WHERE deletedAt IS NULL")
    List<Pekerja> findAllNotDeleted(Sort sort);
}
