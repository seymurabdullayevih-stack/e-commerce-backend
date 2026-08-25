package e_commerce.first.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoRegisterRequest {


    @NotNull(message = "The first name field cannot be left blank.")
    @Size(min = 1, max = 20, message = "Length must be between 3 and 20 characters")
    private String firstName;

    @NotNull(message = "The last name field cannot be left blank.")
    private String lastName;

    @NotBlank(message = "Username cannot be empty")
    private String userName;

    @Email(message = "Email format is invalid")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8,message = "Password must contain at least 8 characters")
    private String password;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9+\\-() ]+$", message = "Invalid phone number format")
    @Size(min = 10, max = 15, message = "Phone number must be between 10 and 15 digits")
    private String phone;
}
