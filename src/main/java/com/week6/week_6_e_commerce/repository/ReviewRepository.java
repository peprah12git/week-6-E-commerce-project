package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Review;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
    // getReviewById
    Optional<Review> findByReviewId(
            @Positive(message = "Review ID must be positive") int reviewId
    );

    // getReviewsByProductId
    List<Review> findByProductIdOrderByReviewDateDesc(
            @Positive(message = "Product ID must be positive") int productId
    );

    // getReviewsByUserId
    List<Review> findByUserId(
            @Positive(message = "User ID must be positive") int userId
    );

    // getAllReviews
    List<Review> findAllByOrderByReviewDateDesc();

    // getAverageRating
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.productId = :productId")
    Double findAverageRatingByProductId(
            @Param("productId") @Positive(message = "Product ID must be positive") int productId
    );
}
