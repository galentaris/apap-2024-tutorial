package apap.tutorial.manpromanpro.restdto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateUserResponseDTO {
    private Long id;
    private String username;
    private String name;
    private String role;
}
