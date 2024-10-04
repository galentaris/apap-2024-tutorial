package apap.tutorial.manpromanpro.restservice;

import org.springframework.beans.factory.annotation.Autowired;

import apap.tutorial.manpromanpro.repository.PekerjaDb;
import apap.tutorial.manpromanpro.repository.ProyekDb;
import apap.tutorial.manpromanpro.service.ProyekService;

public class ProyekRestServiceImpl {
    @Autowired
    ProyekService proyekService;
    
    @Autowired
    ProyekDb proyekDb;

    
}
