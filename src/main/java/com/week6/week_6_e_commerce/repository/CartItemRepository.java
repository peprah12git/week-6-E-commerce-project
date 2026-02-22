package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.CartItem;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    // getCartItemsByUserId
    List<CartItem> findByUserId(
            @Positive(message = "User ID must be positive") int userId
    );

    // getCartItemsWithDetails + getCartItem — fetch by userId + productId
    Optional<CartItem> findByUserIdAndProductId(
            @Positive(message = "User ID must be positive") int userId,
            @Positive(message = "Product ID must be positive") int productId
    );

    // removeFromCart
    void deleteByUserIdAndProductId(
            @Positive(message = "User ID must be positive") int userId,
            @Positive(message = "Product ID must be positive") int productId
    );

    // clearCart
    void deleteByUserId(
            @Positive(message = "User ID must be positive") int userId
    );

    // getCartItemCount
    long countByUserId(
            @Positive(message = "User ID must be positive") int userId
    );

    // getCartTotal — @Query needed since derived methods don't support SUM across joined tables
    @Query("SELECT SUM(ci.quantity * p.price) FROM CartItem ci JOIN Product p ON ci.productId = p.productId WHERE ci.userId = :userId")
    BigDecimal calculateCartTotal(
            @Param("userId") @Positive(message = "User ID must be positive") int userId
    );

}
