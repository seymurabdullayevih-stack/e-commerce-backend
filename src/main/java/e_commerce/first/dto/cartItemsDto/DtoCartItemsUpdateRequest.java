package e_commerce.first.dto.cartItemsDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DtoCartItemsUpdateRequest {

    @NotNull(message = "Quantity cannot be null")
    private Integer quantity;
}
