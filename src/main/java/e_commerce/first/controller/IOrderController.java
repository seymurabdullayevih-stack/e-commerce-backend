package e_commerce.first.controller;

import e_commerce.first.dto.order.*;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IOrderController {

    public DtoOrderResponse saveOrder(Authentication authentication, DtoOrderRequest request);

    public List<DtoOrderSummaryResponse> getAllOrders(Authentication authentication);

    public DtoOrderResponse getByIdOrders(Authentication authentication, Long id);

    public DtoOrderSummaryResponse patchCancelled(Authentication authentication, Long id);

    //---------------ADMIN------------------
    public List<DtoAdminOrderSummaryResponse> getAllOrdersAdmin();

    public DtoAdminOrderSummaryResponse statusUpgrade(DtoAdminStatusOrders request, Long id);
}
