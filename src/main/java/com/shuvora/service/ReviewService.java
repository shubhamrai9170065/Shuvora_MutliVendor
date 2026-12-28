package com.shuvora.service;

import com.shuvora.entity.Product;
import com.shuvora.entity.Review;
import com.shuvora.entity.User;
import com.shuvora.exceptions.ReviewException;
import com.shuvora.request.CreateReviewRequest;

import java.util.List;

public interface ReviewService {
    Review createReview(CreateReviewRequest createReviewRequest, User user , Product product);
    List<Review> getReviewsByProductId(Long productId);
    Review updateReview(Long reviewId,String reviewText,Double reviewRating,Long userId) throws ReviewException;
    void deleteReveiew(Long reviewId,Long userId) throws ReviewException;
    Review getReviewById(Long reviewId) throws ReviewException;
}
