package e_commerce.first.dto.payment;

import e_commerce.first.model.enums.PaymentMethod;
import lombok.Data;

@Data
public class DtoPaymentRequest {

    private PaymentMethod method;
}
