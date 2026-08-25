package e_commerce.first.controller;

import e_commerce.first.dto.payment.DtoAdminPaymentResponse;
import e_commerce.first.dto.payment.DtoPaymentRequest;
import e_commerce.first.dto.payment.DtoPaymentResponse;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IPaymentController {

    public DtoPaymentResponse payOrder(Authentication authentication, Long id, DtoPaymentRequest request);

    public DtoPaymentResponse getPayment(Authentication authentication,Long orderId);

//---------------ADMIN--------------------
    public List<DtoAdminPaymentResponse> adminAllPayment();
}
