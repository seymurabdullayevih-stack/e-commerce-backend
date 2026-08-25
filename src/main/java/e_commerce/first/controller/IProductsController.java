package e_commerce.first.controller;

import e_commerce.first.dto.productsDto.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

public interface IProductsController {

//-----------------ADMIN--------------------------------
    public DtoProductResponse saveProducts(DtoProductRequest request);

    public DtoProductUpdateResponse updateProducts(Long id, DtoProductUpdateRequest request);

    public ResponseEntity<?> deleteProducts(Long id);

//----------------USER---------------------------------

    public Page<DtoProductSummaryResponse> getAllProducts(String search, Long categoryId,
                                                          BigDecimal minPrice, BigDecimal maxPrice ,
                                                          int page, int size);

    public DtoProductsResponseId getProductsById(Long id);

    public DtoProductsResponseId getProductsBySlug(String slug);
}
