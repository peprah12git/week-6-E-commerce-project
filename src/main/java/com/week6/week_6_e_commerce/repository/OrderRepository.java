package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Order;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Integer> {

    // getOrderById
    @EntityGraph(attributePaths = {"orderItems"})
    Optional<Order> findByOrderId(
            @Positive(message = "Order ID must be positive") int orderId
    );

    // getAllOrders
    @EntityGraph(attributePaths = {"orderItems"})
    List<Order> findAllByOrderByOrderDateDesc();

    // getOrdersByUserId — userId is now a plain column, no User join
    @EntityGraph(attributePaths = {"orderItems"})
    List<Order> findByUserIdOrderByOrderDateDesc(
            @Positive(message = "User ID must be positive") int userId
    );

    boolean existsByOrderId(
            @Positive(message = "Order ID must be positive") int orderId
    );
}
