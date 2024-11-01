package apap.tutorial.manpromanpro.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import apap.tutorial.manpromanpro.model.Proyek;

@Repository
public interface ProyekDb extends JpaRepository<Proyek, UUID> {
    List<Proyek> findByNamaContainingIgnoreCaseAndStatusContainingIgnoreCase(String nama, String status, Sort sort);

    List<Proyek> findByNamaContainingIgnoreCase(String nama, Sort sort);

    List<Proyek> findByStatusContainingIgnoreCase(String status, Sort sort);

    @Query("SELECT p FROM Proyek p WHERE deletedAt IS NULL")
    List<Proyek> findAllNotDeleted(Sort sort);

    List<Proyek> findByNamaContainingIgnoreCase(String nama);

}
