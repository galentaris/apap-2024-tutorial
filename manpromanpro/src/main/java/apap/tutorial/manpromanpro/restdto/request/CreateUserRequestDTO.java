package apap.tutorial.manpromanpro.restdto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateUserRequestDTO {
    private String username;
    private String name;
    private String password;
    private String role;
}
