package apap.tutorial.manpromanpro.restdto.request;

import java.util.Date;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.model.Pekerja;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddProyekRequestRestDTO {
    @NotBlank(message = "Nama proyek tidak boleh kosong")
    private String nama;

    @NotBlank(message = "Deskripsi proyek tidak boleh kosong")
    private String deskripsi;

    @NotNull(message = "Tanggal mulai tidak boleh kosong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date tanggalMulai;

    @NotNull(message = "Tanggal selesai tidak boleh kosong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date tanggalSelesai;

    @NotBlank(message = "Status proyek tidak boleh kosong")
    @Pattern(regexp = "ONGOING|STARTED|FINISHED", message = "Status harus antara ONGOING, STARTED, atau FINISHED")
    private String status;

    @NotNull(message = "Developer harus dipilih")
    private Long developer;

    @NotNull(message = "Pekerja proyek tidak boleh kosong")
    private List<Long> listPekerja;

}
