package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

@Validated
@Repository
public interface CategoryInterface extends JpaRepository<Category, Integer> {
    // getAllCategories
    List<Category> findAllByOrderByCategoryNameAsc();

    // getCategoryById
    Optional<Category> findByCategoryId(
            @Positive(message = "Category ID must be positive") int categoryId
    );

    // existence check used in add/update
    boolean existsByCategoryNameIgnoreCase(
            @NotBlank(message = "Category name is required") String categoryName
    );

}
