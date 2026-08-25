package e_commerce.first.dto.payment;

import e_commerce.first.model.PaymentStatus;
import e_commerce.first.model.enums.PaymentMethod;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DtoPaymentResponse {

    private Long id;

    private BigDecimal amount;

    private PaymentMethod method;

    private PaymentStatus status;

    private String transactionId;

    private LocalDateTime createdAt;
}
