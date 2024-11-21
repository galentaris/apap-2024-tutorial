package apap.tutorial.manpromanpro.restservice;

import apap.tutorial.manpromanpro.model.UserModel;
import apap.tutorial.manpromanpro.restdto.request.CreateUserRequestDTO;
import apap.tutorial.manpromanpro.restdto.response.CreateUserResponseDTO;

public interface UserRestService {
    CreateUserResponseDTO addUser(CreateUserRequestDTO createUserRequestDTO);
    String hashPassword(String password);
    UserModel findByUsername(String username);
}
