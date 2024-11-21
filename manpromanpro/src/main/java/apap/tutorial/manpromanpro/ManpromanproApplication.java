package apap.tutorial.manpromanpro;

import apap.tutorial.manpromanpro.model.Role;
import apap.tutorial.manpromanpro.model.UserModel;
import apap.tutorial.manpromanpro.repository.RoleDb;
import apap.tutorial.manpromanpro.repository.UserDb;
import apap.tutorial.manpromanpro.restservice.UserRestService;

import jakarta.transaction.Transactional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ManpromanproApplication {

    public static void main(String[] args) {
        SpringApplication.run(ManpromanproApplication.class, args);
    }

    @Bean
    @Transactional
    CommandLineRunner run(RoleDb roleDb, UserDb userDb, UserRestService userService) {
        return args -> {
            if (roleDb.findByRole("Admin").orElse(null) == null) {
                Role adminRole = new Role();
                adminRole.setRole("Admin");
                roleDb.save(adminRole);
            }

            if (roleDb.findByRole("Human Resource").orElse(null) == null) {
                Role hrRole = new Role();
                hrRole.setRole("Human Resource");
                roleDb.save(hrRole);
            }

            if (roleDb.findByRole("Project Manager").orElse(null) == null) {
                Role pmRole = new Role();
                pmRole.setRole("Project Manager");
                roleDb.save(pmRole);
            }

            if (userDb.findByUsername("admin") == null) {
                UserModel adminUser = new UserModel();
                adminUser.setName("Admin");
                adminUser.setUsername("admin");
                adminUser.setPassword(userService.hashPassword("admin"));
                adminUser.setRole(roleDb.findByRole("Admin").orElse(null));
                userDb.save(adminUser);
            }

            // Dummy User untuk Human Resource
            if (userDb.findByUsername("hr") == null) {
                UserModel hrUser = new UserModel();
                hrUser.setName("Human Resource");
                hrUser.setUsername("hr");
                hrUser.setPassword(userService.hashPassword("hr"));
                hrUser.setRole(roleDb.findByRole("Human Resource").orElse(null));
                userDb.save(hrUser);
            }

            // Dummy User untuk Project Manager
            if (userDb.findByUsername("pm") == null) {
                UserModel pmUser = new UserModel();
                pmUser.setName("Project Manager");
                pmUser.setUsername("pm");
                pmUser.setPassword(userService.hashPassword("pm"));
                pmUser.setRole(roleDb.findByRole("Project Manager").orElse(null));
                userDb.save(pmUser);
            }
        };
    }
}