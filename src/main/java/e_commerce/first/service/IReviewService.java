package e_commerce.first.service;

import e_commerce.first.dto.review.DtoReviewRequest;
import e_commerce.first.dto.review.DtoReviewResponse;

import java.util.List;

public interface IReviewService {


    public DtoReviewResponse postReviews(String userName ,Long id,DtoReviewRequest request);

    public List<DtoReviewResponse> getReviews(Long id);

    public void deleteReviews(String userName, Long id);
}
