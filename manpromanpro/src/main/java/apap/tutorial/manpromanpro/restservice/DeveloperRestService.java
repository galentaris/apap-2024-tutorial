package apap.tutorial.manpromanpro.restservice;

import java.util.List;
import java.util.Optional;

import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.restdto.request.AddDeveloperRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdateDeveloperRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.DeveloperResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.PekerjaResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;

public interface DeveloperRestService {
    DeveloperResponseDTO addDeveloper(AddDeveloperRequestRestDTO developerDTO);
    DeveloperResponseDTO getDeveloperById(Long id);
    DeveloperResponseDTO updateDeveloper(UpdateDeveloperRequestRestDTO developerDTO);
    boolean deleteDeveloperById(Long id);
}
