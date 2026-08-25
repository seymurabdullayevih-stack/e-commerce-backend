package e_commerce.first.dto.productsDto;

import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DtoProductsResponseId {

    private Long id;

    private String name;

    private String description; // tesvir

    private BigDecimal price;

    private Integer stockQuantity;

    private Boolean isActive;

    private Long categoryId;

    private String slug;

    private List<DtoProductsImageResponse> images;
}
