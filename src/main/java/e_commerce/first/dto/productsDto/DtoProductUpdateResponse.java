package e_commerce.first.dto.productsDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoProductUpdateResponse {

    private Long id;

    private String name;

    private String description; // tesvir

    private BigDecimal price;

    private Integer stockQuantity;

    private Boolean isActive;

    private Long categoryId;

    private String slug;
}
