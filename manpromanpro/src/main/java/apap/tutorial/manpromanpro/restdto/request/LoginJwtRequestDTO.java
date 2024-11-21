package apap.tutorial.manpromanpro.restdto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginJwtRequestDTO {
    private String username;
    private String password;
}
