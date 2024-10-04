package apap.tutorial.manpromanpro.restservice;

import java.util.List;

import apap.tutorial.manpromanpro.restdto.request.AddPekerjaRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdatePekerjaRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.PekerjaResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;

public interface PekerjaRestService {
    PekerjaResponseDTO addPekerja(AddPekerjaRequestRestDTO pekerjaDTO);
    List<PekerjaResponseDTO> getAllPekerja();
    PekerjaResponseDTO getPekerjaById(Long idPekerja);
    PekerjaResponseDTO updatePekerjaRest(UpdatePekerjaRequestRestDTO pekerjaDTO);
    void bulkDeletePekerja(List<Long> listIdPekerja) throws EntityNotFoundException, ConstraintViolationException;
}
