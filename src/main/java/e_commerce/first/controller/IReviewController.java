package e_commerce.first.controller;

import e_commerce.first.dto.review.DtoReviewRequest;
import e_commerce.first.dto.review.DtoReviewResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import software.amazon.awssdk.core.Response;

import java.util.List;

public interface IReviewController {

    public DtoReviewResponse postReviews(Authentication authentication, Long id, DtoReviewRequest request);

    public List<DtoReviewResponse> getReviews(Long id);

    public ResponseEntity<?> deleteReviews(Authentication authentication, Long id);
}
