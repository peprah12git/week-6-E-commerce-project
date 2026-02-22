package com.week6.week_6_e_commerce.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "Carts",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "product_id"})
        }
)
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private int cartItemId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "added_at", updatable = false, insertable = false)
    private Timestamp addedAt;

    @Column(name = "updated_at", insertable = false)
    private Timestamp updatedAt;

    // Joined fields from Products — not stored in DB
    @Transient
    private String productName;

    @Transient
    private BigDecimal productPrice;

    @Transient
    private String productDescription;

    public BigDecimal getSubtotal() {
        if (productPrice == null) {
            return BigDecimal.ZERO;
        }
        return productPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
