package e_commerce.first.service.impl;

import e_commerce.first.dto.cartItemsDto.*;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.CartItems;
import e_commerce.first.model.Products;
import e_commerce.first.model.User;
import e_commerce.first.repository.CartItemsRepository;
import e_commerce.first.repository.ProductsRepository;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.ICartItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//
//{
//        "items": [
//        {
//        "id": 1,
//        "productId": 5,
//        "productName": "Nike Air Max",
//        "primaryImage": "nike1.jpg",
//        "price": 89.99,
//        "quantity": 2,
//        "totalPrice": 179.98
//        },
//        {
//        "id": 2,
//        "productId": 8,
//        "productName": "Adidas Ultra",
//        "primaryImage": "adidas1.jpg",
//        "price": 75.00,
//        "quantity": 1,
//        "totalPrice": 75.00
//        }
//        ],
//        "totalPrice": 254.98,
//        "totalItems": 2
//        }

@Service
public class CartItemsServiceImpl implements ICartItemsService {

    @Autowired
    private ProductsRepository repository;

    @Autowired
    private CartItemsRepository cartItemsRepository;

    @Autowired
    private UserRepository userRepository;


    @Override
    public DtoCartItemsResponse postCartItems(String username,DtoCartItemsRequest request) {

        User user = userRepository.findByUserName(username)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,username)));

         Products products = repository.findById(request.getProductId())
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));



// ------------SAVE------------------
        CartItems cartItems = new CartItems();

        cartItems.setUsers(user);
        cartItems.setProducts(products);
        cartItems.setQuantity(request.getQuantity());

        CartItems cartItemsDb = cartItemsRepository.save(cartItems);

//------------RESPONSE-------------------
        DtoCartItemsResponse response = new DtoCartItemsResponse();

        response.setId(cartItemsDb.getId());
        response.setQuantity(cartItemsDb.getQuantity());
        response.setPrice(cartItemsDb.getProducts().getPrice());

        String primaryImage = products.getProductImages() != null
                ? products.getProductImages().stream()
                .filter(image -> image.getIsPrimary())
                .map(image -> image.getUrl())
                .findFirst()
                .orElse(null)
                : null;
        response.setPrimaryImage(primaryImage);

        response.setProductId(cartItemsDb.getProducts().getId());
        response.setProductName(cartItemsDb.getProducts().getName());

        BigDecimal totalPrice = products.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));  // multiply vurmaq ucun istifade olunur

        response.setTotalPrice(totalPrice);




        return response;
    }

    @Override
    public DtoCartResponse getAllCartItems(String userName) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

         List<CartItems> findCartItems = cartItemsRepository.findByUsersId(user.getId());

         List<DtoCartItemsResponse> items = new ArrayList<>();

        BigDecimal totalPrice = BigDecimal.ZERO; // ? bunun niye oldugnu oyren
        for (CartItems cartItemsDb : findCartItems) {

            DtoCartItemsResponse dto = new DtoCartItemsResponse();

            dto.setId(cartItemsDb.getId());
            dto.setPrice(cartItemsDb.getProducts().getPrice());
            dto.setQuantity(cartItemsDb.getQuantity());
            dto.setProductName(cartItemsDb.getProducts().getName());
            dto.setProductId(cartItemsDb.getProducts().getId());

            BigDecimal itemTotal = cartItemsDb.getProducts().getPrice()
                    .multiply(BigDecimal.valueOf(cartItemsDb.getQuantity()));
            dto.setTotalPrice(itemTotal);

            String primaryImage = cartItemsDb.getProducts().getProductImages() != null
                    ? cartItemsDb.getProducts().getProductImages().stream()
                    .filter(image -> image.getIsPrimary())
                    .map(image -> image.getUrl())
                    .findFirst()
                    .orElse(null)
                    :null;
            dto.setPrimaryImage(primaryImage);

            items.add(dto);

            totalPrice = totalPrice.add(itemTotal); // bunuda oyren niye oldugnu

        }

        DtoCartResponse response = new DtoCartResponse();
        response.setItems(items);
        response.setTotalItems(items.size());
        response.setTotalPrice(totalPrice);

        return response;
    }

    @Override
    public void deleteByid(String userName, Long id) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        CartItems cartItems = cartItemsRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.CART_ITEM_NOT_FOUND,id.toString())));

        if(!cartItems.getUsers().getId().equals(user.getId())){
            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        cartItemsRepository.deleteById(id);
    }

    @Override
    public void clearCart(String userName) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        cartItemsRepository.deleteByUsersId(user.getId());
    }

    @Override
    public DtoCartItemsUpdateResponse updateCartItems(String userName,Long id,DtoCartItemsUpdateRequest request) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        CartItems cartItems = cartItemsRepository.findById(id)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.CART_ITEM_NOT_FOUND,null)));

        if(!cartItems.getUsers().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        cartItems.setQuantity(request.getQuantity());

       CartItems cartItemsDb =  cartItemsRepository.save(cartItems);

        DtoCartItemsUpdateResponse response = new DtoCartItemsUpdateResponse();

        response.setQuantity(cartItemsDb.getQuantity());

        return response;
    }
}
