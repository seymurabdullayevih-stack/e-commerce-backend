package e_commerce.first.controller.impl;

import e_commerce.first.controller.ICartItemsController;
import e_commerce.first.dto.cartItemsDto.*;
import e_commerce.first.service.ICartItemsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1")
public class CartItemsControllerImpl implements ICartItemsController {

    @Autowired
    private ICartItemsService service;

    @Override
    @PostMapping(path = "/cart/items")
    public DtoCartItemsResponse postCartItems(Authentication authentication,
                                              @RequestBody @Valid DtoCartItemsRequest request) {

        String userName = authentication.getName();

        return service.postCartItems(userName,request);
    }

    @Override
    @GetMapping(path = "/cart")
    public DtoCartResponse getAllCartItems(Authentication authentication) {

        String userName = authentication.getName();

        return service.getAllCartItems(userName);
    }

    @Override
    @DeleteMapping(path = "/cart/items/{id}")
    public ResponseEntity<?> deleteByid(Authentication authentication,
                                        @PathVariable(name = "id") Long id) {

        String userName = authentication.getName();

        service.deleteByid(userName,id);

        return ResponseEntity.ok("cart items successfully deleted!");
    }

    @Override
    @DeleteMapping(path = "/cart")
    public ResponseEntity<?> clearCart(Authentication authentication) {

        String userName = authentication.getName();

        service.clearCart(userName);

        return ResponseEntity.ok("cart successfully deleted!");
    }

    @Override
    @PatchMapping(path = "/cart/items/{id}")
    public DtoCartItemsUpdateResponse updateCartItems(Authentication authentication,
                                                      @PathVariable(name = "id") Long id,
                                                      @RequestBody DtoCartItemsUpdateRequest request) {
        String userName = authentication.getName();

        return service.updateCartItems(userName,id,request);
    }
}
