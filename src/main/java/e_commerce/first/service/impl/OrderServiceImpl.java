package e_commerce.first.service.impl;

import e_commerce.first.dto.order.*;
import e_commerce.first.dto.orderItems.DtoOrderItemsResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.*;
import e_commerce.first.repository.*;
import e_commerce.first.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//1. Token-dən user tap
//2. Cart-ı tap — boşdursa xəta at
//3. Address-i tap
//4. totalPrice hesabla
//5. Order yarat
//6. Hər cart item → OrderItems yarat
//7. Stock azalt
//8. Cart təmizlə
//9. Response qaytar

@Service
public class OrderServiceImpl implements IOrderService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CartItemsRepository cartItemsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemsRepository orderItemsRepository;



    @Transactional
    @Override
    public DtoOrderResponse saveOrder(String userName, DtoOrderRequest request) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        List<CartItems> cartItems = cartItemsRepository.findByUsersId(user.getId());

        if(cartItems.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.CART_ITEM_NOT_FOUND,null));
        }

        Addresses addresses = addressRepository.findById(request.getAddressId())
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ADDRESS_NOT_FOUND,null)));

        if(!addresses.getUsers().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CartItems items : cartItems){

            BigDecimal itemTotal = items.getProducts().getPrice()
                    .multiply(BigDecimal.valueOf(items.getQuantity()));

            totalPrice = totalPrice.add(itemTotal);
        }

        Orders orders = new Orders();

        orders.setUser(user);
        orders.setAdresses(addresses);
        orders.setTotalPrice(totalPrice);
        orders.setStatus(Status.PENDING);

        Orders ordersDb =  orderRepository.save(orders);

        for(CartItems cart : cartItems){
            Products products = cart.getProducts();

            if(products.getStockQuantity() < cart.getQuantity()){

                throw new BaseException(new ErrorMessage(MessageType.INSUFFICIENT_STOCK,null));

            }


            OrderItems orderItems = new OrderItems();
            orderItems.setOrders(orders);
            orderItems.setPrice(cart.getProducts().getPrice());
            orderItems.setQuantity(cart.getQuantity());
            orderItems.setProducts(cart.getProducts());

            orderItemsRepository.save(orderItems);


            products.setStockQuantity(products.getStockQuantity() - cart.getQuantity());

            productsRepository.save(products);
        }
        cartItemsRepository.deleteByUsersId(user.getId());


        DtoOrderResponse response = new DtoOrderResponse();

        response.setId(ordersDb.getId());
        response.setStatus(ordersDb.getStatus());
        response.setTotalPrice(ordersDb.getTotalPrice());
        response.setCreatedAt(ordersDb.getCreatedAt());
        response.setUpdatedAt(ordersDb.getUpdatedAt());
        response.setAddressCity(addresses.getCity());
        response.setAddressStreet(addresses.getStreet());


        List<DtoOrderItemsResponse> itemsResponses = new ArrayList<>();

        for (CartItems cartItems1 : cartItems){
            DtoOrderItemsResponse dto = new DtoOrderItemsResponse();

            dto.setId(cartItems1.getId());
            dto.setProductId(cartItems1.getProducts().getId());
            dto.setPrice(cartItems1.getProducts().getPrice());
            dto.setQuantity(cartItems1.getQuantity());
            dto.setProductName(cartItems1.getProducts().getName());
            dto.setTotalPrice(cartItems1.getProducts().getPrice()
                    .multiply(BigDecimal.valueOf(cartItems1.getQuantity())));

            String primaryImage = cartItems1.getProducts().getProductImages() != null
                    ? cartItems1.getProducts().getProductImages().stream()
                    .filter(image -> image.getIsPrimary())
                    .map(image ->image.getUrl())
                    .findFirst()
                    .orElse(null)
                    :null;
            dto.setPrimaryImage(primaryImage);

            itemsResponses.add(dto);
        }
        response.setItems(itemsResponses);


        return response;
    }

    @Override
    public List<DtoOrderSummaryResponse> getAllOrders(String userName) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        List<Orders> ordersList = orderRepository.findByUserId(user.getId());

        List<DtoOrderSummaryResponse> responses = new ArrayList<>();

        for(Orders orders : ordersList){
            DtoOrderSummaryResponse dto = new DtoOrderSummaryResponse();

            dto.setId(orders.getId());
            dto.setStatus(orders.getStatus());
            dto.setCreatedAt(orders.getCreatedAt());

            int totalItems = orderItemsRepository.countByOrdersId(orders.getId());
            dto.setTotalItems(totalItems);
            dto.setTotalPrice(orders.getTotalPrice());

            responses.add(dto);
        }


        return responses;
    }

    @Override
    public DtoOrderResponse getByIdOrders(String userName, Long id) {

        DtoOrderResponse response = new DtoOrderResponse();


        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Orders orders = orderRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ORDER_NOT_FOUND,null)));

        if (!orders.getUser().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        List<OrderItems> orderItems = orderItemsRepository.findByOrdersId(orders.getId());

        List<DtoOrderItemsResponse> orderItemsList = new ArrayList<>();

        for (OrderItems orderItemsDb : orderItems){
            DtoOrderItemsResponse dto = new DtoOrderItemsResponse();

            dto.setId(orderItemsDb.getId());
            dto.setProductName(orderItemsDb.getProducts().getName());
            dto.setQuantity(orderItemsDb.getQuantity());
            dto.setPrice(orderItemsDb.getPrice());
            dto.setTotalPrice(orderItemsDb.getPrice()
                    .multiply(BigDecimal.valueOf(orderItemsDb.getQuantity())));

            String primaryImage = orderItemsDb.getProducts().getProductImages() != null
                    ? orderItemsDb.getProducts().getProductImages().stream()
                    .filter(image-> image.getIsPrimary())
                    .map(image->image.getUrl())
                    .findFirst()
                    .orElse(null)
                    : null;
            dto.setPrimaryImage(primaryImage);
            dto.setProductId(orderItemsDb.getProducts().getId());

            orderItemsList.add(dto);

        }

        response.setItems(orderItemsList);
        response.setId(orders.getId());
        response.setUpdatedAt(orders.getUpdatedAt());
        response.setTotalPrice(orders.getTotalPrice());
        response.setStatus(orders.getStatus());
        response.setCreatedAt(orders.getCreatedAt());
        response.setAddressStreet(orders.getAdresses().getStreet());
        response.setAddressCity(orders.getAdresses().getCity());

        return response;
    }

    @Override
    public DtoOrderSummaryResponse patchCancelled(String userName, Long id) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Orders orders = orderRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ORDER_NOT_FOUND,null)));

        if(!orders.getUser().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        if(!orders.getStatus().equals(Status.PENDING)){

            throw new BaseException(new ErrorMessage(MessageType.ORDER_CANNOT_BE_CANCELLED,null));

        }
            orders.setStatus(Status.CANCELLED);

        Orders ordersDb = orderRepository.save(orders);
//------------- REDUCE STOCK --------------------
        List<OrderItems> orderItemsList = orderItemsRepository.findByOrdersId(id);
        for (OrderItems items : orderItemsList){
            Products products = items.getProducts();
            products.setStockQuantity(products.getStockQuantity() + items.getQuantity());
            productsRepository.save(products);
        }
//----------------RESPONSE--------------------------
        DtoOrderSummaryResponse response = new DtoOrderSummaryResponse();

        response.setId(ordersDb.getId());
        response.setTotalItems(orderItemsRepository.countByOrdersId(id));
        response.setStatus(ordersDb.getStatus());
        response.setCreatedAt(ordersDb.getCreatedAt());
        response.setTotalPrice(ordersDb.getTotalPrice());


        return response;
    }

    @Override
    public List<DtoAdminOrderSummaryResponse> getAllOrdersAdmin() {

        List<Orders> ordersList = orderRepository.findAll();

        List<DtoAdminOrderSummaryResponse> responses = new ArrayList<>();

        for (Orders orders : ordersList){
            DtoAdminOrderSummaryResponse dto = new DtoAdminOrderSummaryResponse();

            dto.setId(orders.getId());
            dto.setStatus(orders.getStatus());
            dto.setCreatedAt(orders.getCreatedAt());
            dto.setTotalItems(orderItemsRepository.countByOrdersId(orders.getId()));
            dto.setTotalPrice(orders.getTotalPrice());
            dto.setUserEmail(orders.getUser().getEmail());
            dto.setUserName(orders.getUser().getUsername());

            responses.add(dto);

        }

        return responses;
    }

    @Override
    public DtoAdminOrderSummaryResponse statusUpgrade(DtoAdminStatusOrders request, Long id) {

        Orders orders = orderRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ORDER_NOT_FOUND,null)));

        if(request.isPending()){
            orders.setStatus(Status.PENDING);
        }
        if (request.isDelivered()){
            orders.setStatus(Status.DELIVERED);
        }
        if (request.isShipped()){
            orders.setStatus(Status.SHIPPED);
        }
        if (request.isConfirmed()){
            orders.setStatus(Status.CONFIRMED);
        }
        if (request.isCancelled()){
            orders.setStatus(Status.CANCELLED);
        }

        Orders ordersDB = orderRepository.save(orders);

        //----------RESPONSE----------

        DtoAdminOrderSummaryResponse response = new DtoAdminOrderSummaryResponse();

        response.setId(ordersDB.getId());
        response.setStatus(ordersDB.getStatus());
        response.setUserName(ordersDB.getUser().getUsername());
        response.setUserEmail(ordersDB.getUser().getEmail());
        response.setTotalItems(orderItemsRepository.countByOrdersId(id));
        response.setTotalPrice(ordersDB.getTotalPrice());
        response.setCreatedAt(ordersDB.getCreatedAt());



        return response;
    }
}
