package e_commerce.first.service.impl;


import e_commerce.first.dto.payment.DtoAdminPaymentResponse;
import e_commerce.first.dto.payment.DtoPaymentRequest;
import e_commerce.first.dto.payment.DtoPaymentResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.*;
import e_commerce.first.repository.OrderRepository;
import e_commerce.first.repository.PaymentRepository;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements IPaymentService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentRepository paymentRepository;


    @Override
    public DtoPaymentResponse payOrder(String userName, Long id, DtoPaymentRequest request) {


        //useri tapiriq
        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        //orderID ile orderi tapiriq
        Orders orders = orderRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ORDER_NOT_FOUND,null)));


        // burada eyni oldugnu yoxluyuruq userID ile
        if (!orders.getUser().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));

        }

        // odenildiyni yoxlayiriq
        if (paymentRepository.existsByOrdersId(id)){

            throw new BaseException(new ErrorMessage(MessageType.PAYMENT_ALREADY_DONE,null));
        }
        //Order CONFIRMED-dimi yoxla — yalnız PENDING ödənilə bilər:
        if (!orders.getStatus().equals(Status.PENDING)){

            throw new BaseException(new ErrorMessage(MessageType.ORDER_CANNOT_BE_CANCELLED,null));
        }

        // save edirik
        Payments payments = new Payments();
        payments.setOrders(orders);
        payments.setAmount(orders.getTotalPrice());
        payments.setStatus(PaymentStatus.PAID);
        payments.setMethod(request.getMethod());
        payments.setTransactionId(UUID.randomUUID().toString());
        paymentRepository.save(payments);

        orders.setStatus(Status.CONFIRMED);
        orderRepository.save(orders);

        //------------------------RESPONSE---------------------------
        DtoPaymentResponse response = new DtoPaymentResponse();

        response.setId(payments.getId());
        response.setStatus(payments.getStatus());
        response.setMethod(payments.getMethod());
        response.setTransactionId(payments.getTransactionId());
        response.setCreatedAt(payments.getCreatedAt());
        response.setAmount(payments.getAmount());

        return response;
    }

    @Override
    public DtoPaymentResponse getPayment(String userName, Long orderId) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Payments payments = paymentRepository.findByOrdersId(orderId)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PAYMENT_NOT_FOUND,null)));

        if (!payments.getOrders().getUser().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));

        }

        DtoPaymentResponse response = new DtoPaymentResponse();

        response.setId(payments.getId());
        response.setStatus(payments.getStatus());
        response.setMethod(payments.getMethod());
        response.setTransactionId(payments.getTransactionId());
        response.setAmount(payments.getAmount());
        response.setCreatedAt(payments.getCreatedAt());

        return response;
    }

    @Override
    public List<DtoAdminPaymentResponse> adminAllPayment() {

        List<Payments> payments = paymentRepository.findAll();  // butun odeniselri tapiriq

        List<DtoAdminPaymentResponse> responses = new ArrayList<>();

        for (Payments payments1 : payments){
            DtoAdminPaymentResponse dto = new DtoAdminPaymentResponse();
            dto.setPaymentId(payments1.getId());
            dto.setOrderId(payments1.getOrders().getId());
            dto.setUsername(payments1.getOrders().getUser().getUsername());
            dto.setEmail(payments1.getOrders().getUser().getEmail());
            dto.setStatus(payments1.getStatus());
            dto.setMethod(payments1.getMethod());
            dto.setAmount(payments1.getAmount());
            dto.setCreatedAt(payments1.getCreatedAt());
            dto.setTransactionId(payments1.getTransactionId());

            responses.add(dto);

        }
        return responses;
    }
}
