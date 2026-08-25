package e_commerce.first.dto.ProductsIamgeDto;

import e_commerce.first.model.Products;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class DtoProductsImageResponse {


    private Long id;

    private String url;

    private Boolean isPrimary;


}
