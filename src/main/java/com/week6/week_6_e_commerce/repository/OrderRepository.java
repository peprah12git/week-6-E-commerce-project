package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
