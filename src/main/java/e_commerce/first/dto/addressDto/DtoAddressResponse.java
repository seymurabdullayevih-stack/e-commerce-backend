package e_commerce.first.dto.addressDto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DtoAddressResponse {

    private Long id;

    private String street;

    private String city;

    private String country;

    private Boolean isDefault;
}
