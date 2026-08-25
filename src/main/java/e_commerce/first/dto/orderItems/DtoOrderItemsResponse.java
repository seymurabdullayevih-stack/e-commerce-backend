package e_commerce.first.dto.orderItems;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DtoOrderItemsResponse {

    private Long id;

    private Long productId;

    private String productName;

    private String primaryImage;

    private BigDecimal price;

    private Integer quantity;

    private BigDecimal totalPrice;
}
