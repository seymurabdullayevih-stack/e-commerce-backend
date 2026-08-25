package e_commerce.first.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoLoginRequest {

    @NotNull(message = "Username cannot be empty")
    private String userName;

    @NotNull(message = "password cannot be empty")
    private String password;
}
