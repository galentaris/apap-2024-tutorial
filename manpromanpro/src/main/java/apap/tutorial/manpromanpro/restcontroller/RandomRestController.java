package apap.tutorial.manpromanpro.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apap.tutorial.manpromanpro.restservice.RandomRestService;

@RestController
@RequestMapping("/api")
public class RandomRestController {

    @Autowired
    private RandomRestService randomService;

    @GetMapping("/random")
    public ResponseEntity<?> random() {
        boolean isSuccess = randomService.getRandomBoolean();
        
        if (isSuccess) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
