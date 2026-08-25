package e_commerce.first.dto.productsDto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DtoProductsUserResponse {

    private Long id;

    private String name;

    private BigDecimal price;

    private Integer stockQuantity;

    private String primaryImage;

    private Boolean isActive;

    private Long categoryId;

    private String slug;


}
