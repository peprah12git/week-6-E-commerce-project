package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
