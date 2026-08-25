package e_commerce.first.controller.impl;

import e_commerce.first.controller.IReviewController;
import e_commerce.first.dto.review.DtoReviewRequest;
import e_commerce.first.dto.review.DtoReviewResponse;
import e_commerce.first.service.IReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class ReviewControllerImpl implements IReviewController {

    @Autowired
    private IReviewService service;


    @Override
    @PostMapping(path = "/products/{id}/reviews")
    public DtoReviewResponse postReviews(Authentication authentication,
                                         @PathVariable(name = "id") Long id,
                                         @RequestBody DtoReviewRequest request) {
        String userName = authentication.getName();

        return service.postReviews(userName,id,request);
    }

    @Override
    @GetMapping(path = "/products/{id}/reviews")
    public List<DtoReviewResponse> getReviews(@PathVariable(name = "id") Long id) {


        return service.getReviews(id);
    }

    @Override
    @DeleteMapping(path = "reviews/{id}")
    public ResponseEntity<?> deleteReviews(Authentication authentication,
                                           @PathVariable(name = "id") Long id) {

        String userName = authentication.getName();

        service.deleteReviews(userName,id);

        return ResponseEntity.ok("Reviews successfully delete");
    }
}
