package br.edu.ifpe.oxefood_api.api.acesso;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationDTO {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

}
