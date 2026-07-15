package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.Review;
import com.fooddeliveryplatform.repository.ReviewRepository;
import com.fooddeliveryplatform.service.ReviewService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    @Autowired
    public ReviewServiceImpl(ReviewRepository repository) {
        this.repository = repository;
    }

    @Override
    public Review createReview(Review entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public Review getReviewById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Review not found"));
    }

    @Override
    public List<Review> getAllReviews() {
        return repository.findAll();
    }

    @Override
    public Review updateReview(Long id, Review entity) {
        Review existing = getReviewById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deleteReview(Long id) {
        repository.deleteById(id);
    }
}
