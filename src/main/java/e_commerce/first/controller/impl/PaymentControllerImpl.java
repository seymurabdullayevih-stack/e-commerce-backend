package e_commerce.first.controller.impl;

import e_commerce.first.controller.IPaymentController;
import e_commerce.first.dto.payment.DtoAdminPaymentResponse;
import e_commerce.first.dto.payment.DtoPaymentRequest;
import e_commerce.first.dto.payment.DtoPaymentResponse;
import e_commerce.first.service.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class PaymentControllerImpl implements IPaymentController {

    @Autowired
    private IPaymentService service;


    @Override
    @PostMapping(path = "/payments/{orderId}")
    public DtoPaymentResponse payOrder(Authentication authentication,
                                       @PathVariable(name = "orderId") Long id,
                                       @RequestBody DtoPaymentRequest request) {

        String userName = authentication.getName();

        return service.payOrder(userName,id,request);
    }

    @Override
    @GetMapping(path = "/payments/{orderId}")
    public DtoPaymentResponse getPayment(Authentication authentication,
                                         @PathVariable(name = "orderId") Long orderId) {
        String userName = authentication.getName();

        return service.getPayment(userName,orderId);
    }

    @Override
    @GetMapping(path = "/admin/payments")
    public List<DtoAdminPaymentResponse> adminAllPayment() {


        return service.adminAllPayment();
    }
}
