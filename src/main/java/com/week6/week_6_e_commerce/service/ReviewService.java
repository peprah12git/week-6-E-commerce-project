package com.week6.week_6_e_commerce.service;
import com.week6.week_6_e_commerce.repository.ReviewRepository;
import com.week6.week_6_e_commerce.models.Review;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;

    // addReview
    @Transactional
    public Review addReview(Review review) {
        return reviewRepository.save(review);
    }

    // getReviewById
    public Optional<Review> getReviewById(int reviewId) {
        return reviewRepository.findByReviewId(reviewId);
    }

    // getReviewsByProductId
    public List<Review> getReviewsByProductId(int productId) {
        return reviewRepository.findByProductIdOrderByReviewDateDesc(productId);
    }

    // getReviewsByUserId
    public List<Review> getReviewsByUserId(int userId) {
        return reviewRepository.findByUserId(userId);
    }

    // getAllReviews
    public List<Review> getAllReviews() {
        return reviewRepository.findAllByOrderByReviewDateDesc();
    }

    // updateReview
    @Transactional
    public boolean updateReview(Review review) {
        if (!reviewRepository.existsById(review.getReviewId())) {
            return false;
        }
        reviewRepository.save(review);
        return true;
    }

    // deleteReview
    @Transactional
    public boolean deleteReview(int reviewId) {
        if (!reviewRepository.existsById(reviewId)) {
            return false;
        }
        reviewRepository.deleteById(reviewId);
        return true;
    }
    // getAverageRating
    public double getAverageRating(int productId) {
        Double avg = reviewRepository.findAverageRatingByProductId(productId);
        return avg != null ? avg : 0.0;
    }
}
