package e_commerce.first.dto.ProductsIamgeDto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DtoProductsImageRequest {

    @NotBlank(message = "URL cannot be blank")
    private String url;

    private Boolean isPrimary;
}
