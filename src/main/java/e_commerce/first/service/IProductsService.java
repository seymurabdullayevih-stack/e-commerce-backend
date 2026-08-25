package e_commerce.first.service;

import e_commerce.first.dto.productsDto.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

public interface IProductsService {
//----------------------ADMIN----------------------
    public DtoProductResponse saveProducts(DtoProductRequest request);

    public DtoProductUpdateResponse updateProducts(Long id, DtoProductUpdateRequest request);

    public void deleteProducts(Long id);

//------------------USER---------------------------

    public DtoProductsResponseId getProductsById(Long id);

    public DtoProductsResponseId getProductsBySlug(String slug);

    public Page<DtoProductSummaryResponse> getAllProducts(String search, Long categoryId,
                                                          BigDecimal minPrice, BigDecimal maxPrice,int page,int size);

}
