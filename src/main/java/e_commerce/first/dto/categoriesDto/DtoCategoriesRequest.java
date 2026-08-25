package e_commerce.first.dto.categoriesDto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoCategoriesRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "image cannot be blank")
    private String imageUrl;

    @NotBlank(message = "parentId cannot be blank")
    private Long parentId;

}
