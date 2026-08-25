package e_commerce.first.repository;

import e_commerce.first.model.Addresses;
import e_commerce.first.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {


    List<Orders> findByUserId(Long userId);



}
