package com.shuvora.service.impl;

import com.shuvora.entity.Product;
import com.shuvora.entity.Review;
import com.shuvora.entity.User;
import com.shuvora.exceptions.ReviewException;
import com.shuvora.repository.ReviewRepository;
import com.shuvora.request.CreateReviewRequest;
import com.shuvora.service.ProductService;
import com.shuvora.service.ReviewService;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;
    private final ProductService productService;

    @Override
    public Review createReview(CreateReviewRequest createReviewRequest, User user, Product product) {
        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setReviewText(createReviewRequest.getReviewText());
        review.setRating(createReviewRequest.getReviewRating());
        review.setProductImages(createReviewRequest.getProductImages());
        review.setCreatedAt(LocalDateTime.now());

        product.getReviews().add(review);

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProduct_ProductId(productId);
    }

    @Override
    public Review updateReview(Long reviewId, String reviewText, Double reviewRating, Long userId) throws ReviewException {
        Review review = this.getReviewById(reviewId);
        if(!review.getUser().getUserId().equals(userId)) {
            throw new ReviewException("User id not match. Please enter valid user id");
        }
        review.setReviewText(reviewText);
        review.setRating(reviewRating);

        return reviewRepository.save(review);
    }

    @Override
    public void deleteReveiew(Long reviewId, Long userId) throws ReviewException {
        Review review = this.getReviewById(reviewId);
        if(!review.getUser().getUserId().equals(userId)) {
            throw new ReviewException("User id is not valid. So you can't delete review");
        }
        reviewRepository.delete(review);
    }

    @Override
    public Review getReviewById(Long reviewId) throws ReviewException {
        return reviewRepository.findById(reviewId).orElseThrow(() -> new ReviewException("No review found for id: " + reviewId));
    }
}
