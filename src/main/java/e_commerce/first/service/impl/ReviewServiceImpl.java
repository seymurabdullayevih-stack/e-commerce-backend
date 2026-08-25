package e_commerce.first.service.impl;

import e_commerce.first.dto.review.DtoReviewRequest;
import e_commerce.first.dto.review.DtoReviewResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.Products;
import e_commerce.first.model.Reviews;
import e_commerce.first.model.User;
import e_commerce.first.repository.ProductsRepository;
import e_commerce.first.repository.ReviewRepository;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.IReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewServiceImpl implements IReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductsRepository productsRepository;


//--------POST----------
//1. Token-dən userName al
//2. userName ilə user-i tap
//3. productId ilə məhsulu tap
//4. Bu user bu məhsula əvvəl rəy yazmışmı yoxla → yazmışsa xəta at
//5. rating 1-5 arasındadırmı yoxla
//6. Review yarat → DB-yə yaz
//7. Response qaytar
    @Override
    public DtoReviewResponse postReviews(String userName,Long id, DtoReviewRequest request) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Products products = productsRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));

        if(reviewRepository.existsByUsersIdAndProductsId(user.getId(),id)){

            throw new BaseException(new ErrorMessage(MessageType.REVIEW_ALREADY_EXISTS,null));
        }

        Reviews reviews = new Reviews();

        reviews.setRating(request.getRating());
        reviews.setComment(request.getComment());
        reviews.setUsers(user);
        reviews.setProducts(products);
        reviewRepository.save(reviews);

        DtoReviewResponse response = new DtoReviewResponse();

        response.setId(reviews.getId());
        response.setRating(reviews.getRating());
        response.setComment(reviews.getComment());
        response.setCreatedAt(reviews.getCreatedAt());
        response.setUserName(reviews.getUsers().getUsername());



        return response;
    }

    @Override
    public List<DtoReviewResponse> getReviews(Long id) {

        List<Reviews> reviewsList = reviewRepository.findByProductsId(id);

        List<DtoReviewResponse> responses = new ArrayList<>();

        for(Reviews reviews : reviewsList){
            DtoReviewResponse dto = new DtoReviewResponse();

            dto.setId(reviews.getId());
            dto.setRating(reviews.getRating());
            dto.setComment(reviews.getComment());
            dto.setCreatedAt(reviews.getCreatedAt());
            dto.setUserName(reviews.getUsers().getUsername());

            responses.add(dto);
        }



        return responses;
    }

//    1. Token-dən userName al
//    2. reviewId ilə rəyi tap
//    3. Bu rəy bu userin-dirmi yoxla → deyilsə UNAUTHORIZED
//    4. Sil

    @Override
    public void deleteReviews(String userName, Long id) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Reviews reviews = reviewRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.REVIEW_NOT_FOUND,null)));

        if(!reviews.getUsers().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        reviewRepository.deleteById(id);

    }
}
