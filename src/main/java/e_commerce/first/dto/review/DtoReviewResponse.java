package e_commerce.first.dto.review;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DtoReviewResponse {

    private Long id;

    private String userName;

    private Integer rating;

    private String comment;

    private LocalDateTime createdAt;
}
