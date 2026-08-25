package e_commerce.first.repository;

import e_commerce.first.model.CartItems;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemsRepository extends JpaRepository<CartItems,Long> {

    List<CartItems> findByUsersId(Long userId);

    @Transactional
    void deleteByUsersId(Long userId);
}
