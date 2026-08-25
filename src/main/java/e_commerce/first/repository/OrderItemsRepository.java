package e_commerce.first.repository;

import e_commerce.first.model.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemsRepository extends JpaRepository<OrderItems,Long> {

    int countByOrdersId(Long orderId);

    List<OrderItems> findByOrdersId(Long orderId);
}
