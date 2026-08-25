package e_commerce.first.dto.review;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DtoReviewRequest {

    @NotNull(message = "Rating cannot be null")
    @Min(value = 1, message = "Rating minimum 1 olmalıdır")
    @Max(value = 5, message = "Rating maximum 5 olmalıdır")
    private Integer rating;

    private String comment;
}
