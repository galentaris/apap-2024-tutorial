package apap.tutorial.manpromanpro.service;

import java.util.List;
import apap.tutorial.manpromanpro.model.Developer;
import apap.tutorial.manpromanpro.model.Proyek;

public interface DeveloperService {
    Developer addDeveloper(Developer developer);
    List<Developer> getAllDeveloper();
    Developer getDeveloperById(Long idDeveloper);
    Developer updateDeveloper(Developer developer);
    void deleteDeveloper(Developer developer);
}
