package com.shuvora.controller;

import com.shuvora.entity.Product;
import com.shuvora.entity.Review;
import com.shuvora.entity.User;
import com.shuvora.exceptions.ProductException;
import com.shuvora.exceptions.ReviewException;
import com.shuvora.exceptions.UserException;
import com.shuvora.request.CreateReviewRequest;
import com.shuvora.request.UpdateReviewRequest;
import com.shuvora.request.UpdateSellerRequest;
import com.shuvora.response.ApiResponse;
import com.shuvora.service.ProductService;
import com.shuvora.service.ReviewService;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final UserService userService;
    private final ProductService productService;

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getReviewByProductId(@PathVariable Long productId){
        List<Review> reviews = reviewService.getReviewsByProductId(productId);
        return ResponseEntity.ok(reviews);
    }

    @PostMapping("/product/{productId}")
    public ResponseEntity<Review> writeReview(@RequestBody CreateReviewRequest createReviewRequest, @PathVariable Long productId,
                                              @RequestHeader("Authorization") String jwt) throws UserException, ProductException {
        User user = userService.findUserByJwtToken(jwt);
        Product product = productService.findProductById(productId);

        Review review = reviewService.createReview(createReviewRequest, user, product);
        return ResponseEntity.ok(review);
    }

    @PatchMapping("/updateReview/{reviewId}")
    public ResponseEntity<Review> updateReview(@RequestBody UpdateReviewRequest request,
                                               @PathVariable Long reviewId,
                                               @RequestHeader("Authorization") String jwt) throws UserException, ReviewException {
            User user = userService.findUserByJwtToken(jwt);
            Review review = reviewService.updateReview(reviewId,request.getReviewText(),request.getReviewRating(),user.getUserId());
            return ResponseEntity.ok(review);
    }

    @DeleteMapping("/deleteReview/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long reviewId,
                                                    @RequestHeader("Authorization") String jwt) throws UserException, ReviewException {
        User user = userService.findUserByJwtToken(jwt);
        reviewService.deleteReveiew(reviewId,user.getUserId());
        ApiResponse response = new ApiResponse();
        response.setMessage("Review deleted successfully");
        return ResponseEntity.ok(response);
    }
}
