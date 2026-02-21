package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
}
