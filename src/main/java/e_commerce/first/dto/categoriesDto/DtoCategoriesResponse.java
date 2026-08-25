package e_commerce.first.dto.categoriesDto;

import e_commerce.first.dto.productsDto.DtoProductResponse;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoCategoriesResponse {

    private Long id;

    private String name;

    private String imageUrl;

    private String slug;

    private Long parentId;

    private List<DtoProductResponse> products;
}
