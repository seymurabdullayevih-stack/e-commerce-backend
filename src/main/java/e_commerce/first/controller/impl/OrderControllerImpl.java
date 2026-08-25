package e_commerce.first.controller.impl;

import e_commerce.first.controller.IOrderController;
import e_commerce.first.dto.order.*;
import e_commerce.first.service.IOrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class OrderControllerImpl implements IOrderController {

    @Autowired
    private IOrderService service;

    @Override
    @PostMapping(path = "/orders")
    public DtoOrderResponse saveOrder(Authentication authentication,
                                      @RequestBody @Valid DtoOrderRequest request) {

        String userName = authentication.getName();


        return service.saveOrder(userName,request);
    }

    @Override
    @GetMapping(path = "/orders")
    public List<DtoOrderSummaryResponse> getAllOrders(Authentication authentication) {

        String userName = authentication.getName();

        return service.getAllOrders(userName);
    }

    @Override
    @GetMapping(path = "/orders/{id}")
    public DtoOrderResponse getByIdOrders(Authentication authentication,
                                          @PathVariable(name = "id") Long id) {

        String userName = authentication.getName();

        return service.getByIdOrders(userName,id);
    }

    @Override
    @PatchMapping(path = "/orders/{id}/cancel")
    public DtoOrderSummaryResponse patchCancelled(Authentication authentication,
                                                  @PathVariable(name = "id") Long id) {
        String userName = authentication.getName();

        return service.patchCancelled(userName,id);
    }

    @Override
    @GetMapping(path = "/admin/orders")
    public List<DtoAdminOrderSummaryResponse> getAllOrdersAdmin() {


        return service.getAllOrdersAdmin();
    }

    @Override
    @PatchMapping(path = "/admin/{id}/status")
    public DtoAdminOrderSummaryResponse statusUpgrade(@RequestBody DtoAdminStatusOrders request,
                                                      @PathVariable(name = "id") Long id) {


        return service.statusUpgrade(request,id);
    }
}
