package e_commerce.first.dto.productsDto;

import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoProductResponse {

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
