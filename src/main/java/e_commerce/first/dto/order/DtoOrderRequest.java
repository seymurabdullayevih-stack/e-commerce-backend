package e_commerce.first.dto.order;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DtoOrderRequest {

    @NotNull(message = "Address cannot be null")
    private Long addressId;
}
