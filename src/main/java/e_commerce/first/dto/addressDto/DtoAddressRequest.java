package e_commerce.first.dto.addressDto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DtoAddressRequest {

    @NotBlank(message = "Street cannot be blank")
    private String street;

    @NotBlank(message = "City cannot be blank")
    private String city;

    @NotBlank(message = "Country cannot be blank")
    private String country;

    private Boolean isDefault;
}
