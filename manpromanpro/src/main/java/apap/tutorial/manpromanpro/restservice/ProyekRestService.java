package apap.tutorial.manpromanpro.restservice;

import java.util.List;
import java.util.UUID;

import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.restdto.request.AddProyekRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.request.UpdateProyekRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.PekerjaResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.ProyekResponseDTO;

public interface ProyekRestService {
    ProyekResponseDTO addProyek(AddProyekRequestRestDTO proyekDTO);
    ProyekResponseDTO getProyekById(UUID idProyek);
    ProyekResponseDTO updateProyekRest(UpdateProyekRequestRestDTO proyekDTO);
    boolean deleteProyekById(UUID id) throws Exception;
    List<ProyekResponseDTO> searchProyekByNama(String nama);
    List<ProyekResponseDTO> getAllProyek();
}
