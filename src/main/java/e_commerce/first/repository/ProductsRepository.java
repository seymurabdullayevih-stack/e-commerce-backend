package e_commerce.first.repository;

import e_commerce.first.model.Categories;
import e_commerce.first.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductsRepository extends JpaRepository<Products,Long> {

    boolean existsBySlug(String slug);

    Optional<Products> findBySlug(String slug);
}
