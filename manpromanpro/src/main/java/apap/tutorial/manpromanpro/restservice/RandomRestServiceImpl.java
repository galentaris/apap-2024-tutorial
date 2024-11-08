package apap.tutorial.manpromanpro.restservice;

import java.util.Random;
import org.springframework.stereotype.Service;

@Service
public class RandomRestServiceImpl implements RandomRestService{
    private final Random random = new Random();

    @Override
    public boolean getRandomBoolean() {
        return random.nextBoolean();
    }
}
