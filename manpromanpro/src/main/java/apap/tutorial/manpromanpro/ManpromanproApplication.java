package apap.tutorial.manpromanpro;

import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.model.Pekerja;
import apap.tutorial.manpromanpro.model.Proyek;
import apap.tutorial.manpromanpro.repository.DeveloperDb;
import apap.tutorial.manpromanpro.service.DeveloperService;
import apap.tutorial.manpromanpro.service.ProyekService;
import apap.tutorial.manpromanpro.service.PekerjaService;
import apap.tutorial.manpromanpro.dto.request.AddProyekRequestDTO;
import com.github.javafaker.Faker;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class ManpromanproApplication {
	public static void main(String[] args) {
		SpringApplication.run(ManpromanproApplication.class, args);
	}

	@Bean
	@Transactional
	CommandLineRunner run(ProyekService proyekService, DeveloperService developerService,
			PekerjaService pekerjaService) {
		return args -> {
			var faker = new Faker(new Locale("in-ID"));
            int jumlahData = 100;

            // Generate Proyeks, Developers, and Pekerjas
            for (int i = 0; i < jumlahData; i++) {
                // Generate Developer
                Developer developer = new Developer();
                developer.setNama(truncateToLength(faker.name().fullName(), 30));
                developer.setAlamat(truncateToLength(faker.address().fullAddress(), 255));
                developer.setTanggalBerdiri(faker.date().birthday(1, 20));
                developer.setEmail(faker.internet().emailAddress());
                var savedDeveloper = developerService.addDeveloper(developer);

                // Generate Pekerja
                Pekerja pekerja = new Pekerja();
                pekerja.setNama(faker.name().fullName());
                pekerja.setUsia(faker.number().numberBetween(20, 60));
                pekerja.setPekerjaan(truncateToLength(faker.job().title(), 30)); // Ensuring max 30 chars
                pekerja.setBiografi(truncateToLength(faker.lorem().paragraph(), 255));
                var savedPekerja = pekerjaService.addPekerja(pekerja);

                // Generate Proyek
                Proyek proyek = new Proyek();
                proyek.setNama(truncateToLength(faker.company().buzzword(), 30));
                proyek.setDeskripsi(truncateToLength(faker.lorem().sentence(), 255));
                proyek.setTanggalMulai(faker.date().past(365, TimeUnit.DAYS));
                proyek.setTanggalSelesai(faker.date().future(365, TimeUnit.DAYS));
                proyek.setStatus("STARTED");
                proyek.setDeveloper(savedDeveloper);

                // Assign pekerja to proyek
                List<Pekerja> pekerjaList = new ArrayList<>();
                pekerjaList.add(savedPekerja);
                proyek.setListPekerja(pekerjaList);
                proyekService.addProyek(proyek);
            }
		};
	}

	private String truncateToLength(String value, int maxLength) {
        return (value.length() > maxLength) ? value.substring(0, maxLength) : value;
    }
}
