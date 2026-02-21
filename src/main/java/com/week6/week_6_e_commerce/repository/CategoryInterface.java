package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryInterface extends JpaRepository<Category, Integer> {
}
