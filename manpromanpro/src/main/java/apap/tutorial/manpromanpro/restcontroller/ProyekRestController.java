package apap.tutorial.manpromanpro.restcontroller;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.*;

import apap.tutorial.manpromanpro.restdto.request.AddProyekRequestRestDTO;
import apap.tutorial.manpromanpro.restdto.response.BaseResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.ProyekResponseDTO;
import apap.tutorial.manpromanpro.restservice.ProyekRestService;

@RestController
@RequestMapping("/api/proyek")
public class ProyekRestController {

    @Autowired
    ProyekRestService proyekRestService;

    @PostMapping("/add")
    public ResponseEntity<?> addPekerja(@Valid @RequestBody AddProyekRequestRestDTO pekerjaDTO,
                                           BindingResult bindingResult) {
        var baseResponseDTO = new BaseResponseDTO<ProyekResponseDTO>();

        // if (bindingResult.hasFieldErrors()) {
        //     String errorMessages = "";
        //     List<FieldError> errors = bindingResult.getFieldErrors();
        //     for (FieldError error : errors) {
        //         errorMessages += error.getDefaultMessage() + "; ";
        //     }

        //     baseResponseDTO.setStatus(HttpStatus.BAD_REQUEST.value());
        //     baseResponseDTO.setMessage(errorMessages);
        //     baseResponseDTO.setTimestamp(new Date());
        //     return new ResponseEntity<>(baseResponseDTO, HttpStatus.BAD_REQUEST);
        // }

        // PekerjaResponseDTO pekerja = pekerjaRestService.addPekerja(pekerjaDTO);
        // if (pekerja == null) {
        //     baseResponseDTO.setStatus(HttpStatus.NOT_FOUND.value());
        //     baseResponseDTO.setMessage(String.format("Data pekerja tidak ditemukan"));
        //     baseResponseDTO.setTimestamp(new Date());
        //     return new ResponseEntity<>(baseResponseDTO, HttpStatus.NOT_FOUND);
        // }

        // baseResponseDTO.setStatus(HttpStatus.CREATED.value());
        // baseResponseDTO.setData(pekerja);
        // baseResponseDTO.setMessage(String.format("Pekerja dengan ID %s berhasil ditambahkan", pekerja.getId()));
        // baseResponseDTO.setTimestamp(new Date());

        return new ResponseEntity<>(baseResponseDTO, HttpStatus.CREATED);
    }
}