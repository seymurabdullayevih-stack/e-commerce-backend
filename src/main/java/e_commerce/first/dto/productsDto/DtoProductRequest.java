package e_commerce.first.dto.productsDto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoProductRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    private String description; // tesvir

    @NotBlank(message = "price cannot be blank")
    private BigDecimal price;

    @NotBlank(message = "stock quanttiy cannot be blank")
    private Integer stockQuantity;

    @NotBlank(message = "categoryId cannot be blank")
    private Long categoryId;

    private Boolean isActive;

    private String imageUrl;
}
