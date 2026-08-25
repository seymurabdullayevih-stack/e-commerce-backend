package e_commerce.first.repository;

import e_commerce.first.model.ProductImages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductsImageRepository extends JpaRepository<ProductImages,Long> {

    boolean existsByProductsIdAndId(Long productId, Long imageId);

    List<ProductImages> findByProductsId(Long productId);
}
