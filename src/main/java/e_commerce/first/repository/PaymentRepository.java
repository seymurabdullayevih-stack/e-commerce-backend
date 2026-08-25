package e_commerce.first.repository;

import e_commerce.first.model.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payments,Long> {

    boolean existsByOrdersId(Long orderId);

    Optional<Payments> findByOrdersId(Long orderId);
}
