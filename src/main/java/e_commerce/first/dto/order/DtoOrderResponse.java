package e_commerce.first.dto.order;

import e_commerce.first.dto.orderItems.DtoOrderItemsResponse;
import e_commerce.first.model.Status;
import lombok.Data;
import org.w3c.dom.stylesheets.LinkStyle;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class DtoOrderResponse {

    private Long id;

    private Status status;

    private BigDecimal totalPrice;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String addressStreet;

    private String addressCity;

    private List<DtoOrderItemsResponse> items;
}
