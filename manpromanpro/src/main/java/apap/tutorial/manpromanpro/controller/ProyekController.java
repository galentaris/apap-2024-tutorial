package apap.tutorial.manpromanpro.controller;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import apap.tutorial.manpromanpro.controller.DTO.ProyekDTO;
import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.service.ProyekService;

@Controller
public class ProyekController {

    @Autowired
    private ProyekService proyekService;

    @GetMapping("/")
    private String home() {
        return "home";
    }

    @GetMapping("/proyek/add")
    public String addProyekForm(Model model) {
        // Membuat DTO baru sebagai isian form pengguna
        var proyekDTO = new ProyekDTO();
        model.addAttribute("proyekDTO", proyekDTO);
        return "form-add-proyek";
    }

    @PostMapping("/proyek/add")
    public String addProyek(@ModelAttribute ProyekDTO proyekDTO, Model model) {
        // Generate UUID baru untuk proyek
        UUID idProyek = UUID.randomUUID();
        
        // Membuat objek proyek baru dengan data dari DTO
        var proyek = new Proyek(idProyek, proyekDTO.getNama(), proyekDTO.getTanggalMulai(), 
                                proyekDTO.getTanggalSelesai(), proyekDTO.getStatus(), proyekDTO.getDeveloper());
        //Saat tanggal Mulai lebih dari tanggal selesai
        if (proyek.compareDate(proyekDTO.getTanggalMulai(), proyekDTO.getTanggalSelesai())) {
            return "error-date";
        }

        // Memanggil service untuk menambahkan proyek
        proyekService.createProyek(proyek);

        // add variabel id proyek ke 'id' untuk dirender di thymeleaf
        model.addAttribute("id", proyek.getId());

        // add variabel nama proyek ke 'Nama' untuk dirender di thymeleaf
        model.addAttribute("Nama", proyek.getNama());

        return "success-add-proyek";
    }

    @GetMapping("/proyek/viewall")
    public String listProyek(Model model) {
        // Mengambil semua proyek yang telah tersimpan
        List<Proyek> listProyek = proyekService.getAllProyek();

        // Add listProyek ke 'listProyek' untuk dirender di thymeleaf
        model.addAttribute("listProyek", listProyek);

        return "viewall-proyek";
    }

    // @GetMapping("/proyek")
    // public String detailProyek(@RequestParam(value = "id") UUID id, Model model) {
    //     // Mengambil proyek berdasarkan id
    //     var proyek = proyekService.getProyekById(id);

    //     // Add proyek ke 'proyek' untuk dirender di thymeleaf
    //     model.addAttribute("proyek", proyek);

    //     return "view-proyek";
    // }

    @GetMapping("/proyek/{id}")
    public String detailProyek(@PathVariable(value = "id") UUID id, Model model) {
        // Mengambil proyek berdasarkan id
        var proyek = proyekService.getProyekById(id);

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", new Locale("in", "ID"));

        String formattedTanggalMulai = sdf.format(proyek.getTanggalMulai());
        String formattedTanggalSelesai = sdf.format(proyek.getTanggalSelesai());

        // Add proyek ke 'proyek' untuk dirender di thymeleaf
        model.addAttribute("proyek", proyek);
        model.addAttribute("formattedTanggalMulai", formattedTanggalMulai);
        model.addAttribute("formattedTanggalSelesai", formattedTanggalSelesai);

        return "view-proyek";
    }

    @GetMapping("/proyek/{id}/update")
    public String updateProyekForm(@PathVariable(value = "id") UUID id, Model model) {
        var proyekDTO = new ProyekDTO();
        var proyek = proyekService.getProyekById(id);

        proyekDTO.setId(id);
        proyekDTO.setNama(proyek.getNama());
        proyekDTO.setTanggalMulai(proyek.getTanggalMulai());
        proyekDTO.setTanggalSelesai(proyek.getTanggalSelesai());
        proyekDTO.setStatus(proyek.getStatus());
        proyekDTO.setDeveloper(proyek.getDeveloper());

        model.addAttribute("proyekDTO", proyekDTO);
        model.addAttribute("proyek", proyek);

        return "form-update-proyek";
    }

    // @GetMapping("/proyek/update")
    // public String successUpdateProyek(@PathVariable(value = "id") UUID id, Model model) {
    //     var proyekDTO = new ProyekDTO();
    //     var proyek = proyekService.getProyekById(id);

    //     model.addAttribute("proyekDTO", proyekDTO);
    //     model.addAttribute("proyek", proyek);

    //     return "success-update-proyek";
    // }

    @PostMapping("/proyek/{id}/update") 
    public String updateProyek(@PathVariable(value = "id") UUID id, @ModelAttribute ProyekDTO proyekDTO, Model model) {
        var proyek = proyekService.getProyekById(id);

        proyekService.updateProyek(proyek, proyekDTO.getNama(), proyekDTO.getTanggalMulai(), proyekDTO.getTanggalSelesai(), proyekDTO.getStatus(), proyekDTO.getDeveloper());

        //Saat tanggal Mulai lebih dari tanggal selesai
        if (proyek.compareDate(proyekDTO.getTanggalMulai(), proyekDTO.getTanggalSelesai())) {
            return "error-date";
        }

        model.addAttribute("proyek", proyek);

        return "success-update-proyek";
    }

    @GetMapping("/proyek/{id}/delete")
    public String deleteProyekPage(@PathVariable(value = "id") UUID id, Model model) {
        var proyek = proyekService.getProyekById(id);

        proyekService.deleteProyek(proyek);

        model.addAttribute("proyek", proyek);
        return "success-delete-proyek";
    }
}
