package e_commerce.first.dto.order;

import e_commerce.first.model.Status;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DtoOrderSummaryResponse {

    private Long id;

    private Status status;

    private BigDecimal totalPrice;

    private LocalDateTime createdAt;

    private Integer totalItems;
}
