package e_commerce.first.controller.impl;

import e_commerce.first.controller.ICategoriesController;
import e_commerce.first.dto.categoriesDto.DtoCategoriesRequest;
import e_commerce.first.dto.categoriesDto.DtoCategoriesResponse;
import e_commerce.first.dto.productsDto.DtoProductSummaryResponse;
import e_commerce.first.service.ICategoriesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class CategoriesControllerImpl implements ICategoriesController {

    @Autowired
    private ICategoriesService categoriesService;

    @Override
    @PostMapping(path = "/admin/categories")
    public DtoCategoriesResponse postSaveCategories(@RequestBody DtoCategoriesRequest dtoCategoriesRequest) {


        return categoriesService.postSaveCategories(dtoCategoriesRequest);
    }

    @Override
    @PatchMapping(path = "/admin/categories/{id}")
    public DtoCategoriesResponse updateCategories(@PathVariable(name = "id") Long id,
                                                  @RequestBody @Valid DtoCategoriesRequest dtoCategoriesRequest) {

        return categoriesService.updateCategories(id,dtoCategoriesRequest);
    }

    @Override
    @DeleteMapping(path = "/admin/categories/{id}")
    public ResponseEntity<?> deleteCategories(@PathVariable(name = "id") Long id) {

        categoriesService.deleteCategories(id);

        return ResponseEntity.ok("Categories successufully deleted!");
    }

    @Override
    @GetMapping(path = "/categories")
    public List<DtoCategoriesResponse> getAllCategories() {

        return categoriesService.getAllCategories();
    }

    @Override
    @GetMapping(path = "/categories/{id}/products")
    public List<DtoProductSummaryResponse> getByIdCategoriesAndProducts(@PathVariable(name = "id") Long id) {

        return categoriesService.getByIdCategoriesAndProducts(id);
    }

    @Override
    @GetMapping(path = "/categories/{id}")
    public DtoCategoriesResponse getFindByIdCategory(@PathVariable(name = "id") Long id) {

        return categoriesService.getFindByIdCategory(id);
    }

    @Override
    @GetMapping(path = "/categories/slug/{slug}")
    public DtoCategoriesResponse getFindBySlugCategory(@PathVariable(name = "slug") String slug) {

        return categoriesService.getFindBySlugCategory(slug);
    }

    @Override
    @GetMapping(path = "/{id}/subcategories")
    public List<DtoCategoriesResponse> getSubCategories(@PathVariable(name = "id") Long id) {

        return categoriesService.getSubCategories(id);
    }


}
