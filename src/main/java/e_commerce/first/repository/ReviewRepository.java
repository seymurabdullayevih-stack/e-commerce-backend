package e_commerce.first.repository;

import e_commerce.first.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Reviews,Long> {

    boolean existsByUsersIdAndProductsId(Long userId, Long productId);

    List<Reviews> findByProductsId(Long productId);
}
