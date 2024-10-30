package apap.tutorial.manpromanpro.restdto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Data;
import lombok.Getter;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;

import apap.tutorial.manpromanpro.model.Proyek;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddDeveloperRequestRestDTO {
    @NotEmpty(message = "Nama Developer tidak boleh kosong")
    private String nama;

    @NotEmpty(message = "Alamat tidak boleh kosong")
    private String alamat;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date tanggalBerdiri;

    @NotEmpty(message = "Email tidak boleh kosong")
    private String email;

    private List<UUID> listProyek;
}