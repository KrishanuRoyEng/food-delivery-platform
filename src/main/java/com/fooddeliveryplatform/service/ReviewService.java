package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Review;
import java.util.List;

public interface ReviewService {
    Review createReview(Review entity);
    Review getReviewById(Long id);
    List<Review> getAllReviews();
    Review updateReview(Long id, Review entity);
    void deleteReview(Long id);
}
