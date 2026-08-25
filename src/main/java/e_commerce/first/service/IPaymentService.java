package e_commerce.first.service;

import e_commerce.first.dto.payment.DtoAdminPaymentResponse;
import e_commerce.first.dto.payment.DtoPaymentRequest;
import e_commerce.first.dto.payment.DtoPaymentResponse;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IPaymentService {

    public DtoPaymentResponse payOrder(String userName,Long id,DtoPaymentRequest request);

    public DtoPaymentResponse getPayment(String userName, Long orderId);

    public List<DtoAdminPaymentResponse> adminAllPayment();
}
