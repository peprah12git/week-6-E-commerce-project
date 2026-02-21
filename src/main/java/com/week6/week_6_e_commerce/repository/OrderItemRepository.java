package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
}
