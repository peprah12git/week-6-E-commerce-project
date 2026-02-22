package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // getAllProducts — EntityGraph eagerly fetches category + inventory in one query
    @EntityGraph(attributePaths = {"category", "inventory"})
    List<Product> findAllByOrderByProductIdDesc();

    // getProductById
    @EntityGraph(attributePaths = {"category", "inventory"})
    Optional<Product> findByProductId(int id);

    // getProductsByCategory — Spring derives the JOIN from the method name
    @EntityGraph(attributePaths = {"category", "inventory"})
    List<Product> findByCategoryCategoryNameOrderByProductNameAsc(String categoryName);

    // searchProducts — Spring derives LIKE conditions from the method name
    @EntityGraph(attributePaths = {"category", "inventory"})
    List<Product> findByProductNameContainingOrDescriptionContaining(String name, String description);
}