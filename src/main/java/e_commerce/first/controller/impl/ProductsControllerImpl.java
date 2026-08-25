package e_commerce.first.controller.impl;

import e_commerce.first.controller.IProductsController;
import e_commerce.first.dto.productsDto.*;
import e_commerce.first.service.IProductsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class ProductsControllerImpl implements IProductsController {

    @Autowired
    private IProductsService productsService;


    @Override
    @PostMapping(path = "/admin/products")
    public DtoProductResponse saveProducts(@RequestBody @Valid DtoProductRequest request) {

        return productsService.saveProducts(request);
    }

    @Override
    @PatchMapping(path = "/admin/products/{id}")
    public DtoProductUpdateResponse updateProducts(@PathVariable(name = "id") Long id,
                                                   @RequestBody DtoProductUpdateRequest request) {
        return productsService.updateProducts(id,request);
    }

    @Override
    @DeleteMapping(path = "/admin/products/{id}")
    public ResponseEntity<?> deleteProducts(@PathVariable(name = "id") Long id) {
        productsService.deleteProducts(id);

        return ResponseEntity.ok("Products successfully deleted!");
    }

    @Override
    @GetMapping(path = "/products")
    public Page<DtoProductSummaryResponse> getAllProducts(@RequestParam(required = false) String search,
                                                          @RequestParam(required = false) Long categoryId,
                                                          @RequestParam(required = false) BigDecimal minPrice,
                                                          @RequestParam(required = false) BigDecimal maxPrice,
                                                          @RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "20")int size) {

        return productsService.getAllProducts(search,categoryId,minPrice,maxPrice,page,size);
    }

    @Override
    @GetMapping(path = "/products/{id}")
    public DtoProductsResponseId getProductsById(@PathVariable(name = "id") Long id) {

        return productsService.getProductsById(id);
    }

    @Override
    @GetMapping(path = "/products/slug/{slug}")
    public DtoProductsResponseId getProductsBySlug(@PathVariable(name = "slug") String slug) {

        return productsService.getProductsBySlug(slug);
    }
}
