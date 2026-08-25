package e_commerce.first.service;

import e_commerce.first.dto.cartItemsDto.*;

public interface ICartItemsService {


    public DtoCartItemsResponse postCartItems(String userName, DtoCartItemsRequest request);

    public DtoCartResponse getAllCartItems(String userName);

    public void deleteByid(String userName,Long id);

    public void clearCart(String userName);

    public DtoCartItemsUpdateResponse updateCartItems(String userName,Long id,DtoCartItemsUpdateRequest request);
}
