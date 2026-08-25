package e_commerce.first.dto.productsDto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DtoProductSummaryResponse {

    private Long id;

    private String name;

    private BigDecimal price;

    private String primaryImage;

    private Integer stockQuantity;

    private String slug;

    private String categoryName;
}
