package e_commerce.first.dto.cartItemsDto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DtoCartItemsRequest {


    @NotNull(message = "Product id cannot be null")
    private Long productId;

    @NotNull(message = "Quantity cannot be null")
    private Integer quantity;
}
