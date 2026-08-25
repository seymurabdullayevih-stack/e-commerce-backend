package e_commerce.first.controller;

import e_commerce.first.dto.cartItemsDto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import software.amazon.awssdk.core.Response;

public interface ICartItemsController {

    public DtoCartItemsResponse postCartItems(Authentication authentication ,DtoCartItemsRequest request);

    public DtoCartResponse getAllCartItems(Authentication authentication);

    public ResponseEntity<?> deleteByid(Authentication authentication,Long id);

    public ResponseEntity<?> clearCart(Authentication authentication);

    public DtoCartItemsUpdateResponse updateCartItems(Authentication authentication, Long id, DtoCartItemsUpdateRequest request);
}
