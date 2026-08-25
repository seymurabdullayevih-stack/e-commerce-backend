package e_commerce.first.repository;

import e_commerce.first.model.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriesRepository extends JpaRepository<Categories,Long> {

    boolean existsBySlug(String slug);

    Optional<Categories> findBySlug(String slug);

    List<Categories> findByParentId(Long parentId);
}
