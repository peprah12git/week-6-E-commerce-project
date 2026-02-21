package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
}
