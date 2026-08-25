package e_commerce.first.service;

import e_commerce.first.dto.order.*;
import e_commerce.first.dto.orderItems.DtoOrderItemsResponse;
import e_commerce.first.model.Status;

import java.util.List;

public interface IOrderService {

    //-----------------------USER--------------------------------------
    public DtoOrderResponse saveOrder(String userName, DtoOrderRequest request);

    public List<DtoOrderSummaryResponse> getAllOrders(String userName);

    public DtoOrderResponse getByIdOrders(String userName, Long id);

    public DtoOrderSummaryResponse patchCancelled(String userName,Long id);

    //-----------------ADMIN------------------------------

    public List<DtoAdminOrderSummaryResponse> getAllOrdersAdmin();

    public DtoAdminOrderSummaryResponse statusUpgrade(DtoAdminStatusOrders request, Long id);
}
