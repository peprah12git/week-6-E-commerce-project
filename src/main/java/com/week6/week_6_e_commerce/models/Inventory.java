package com.week6.week_6_e_commerce.models;

import jakarta.persistence.*;
import lombok.Data;
import java.sql.Timestamp;
import java.util.List;

@Data
@Entity
@Table(name = "Inventory")
public class Inventory {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "inventory_id")
        private int inventoryId;

        @Column(name = "product_id")
        private int productId;

        @Transient
        private String productName;

        @Column(name = "quantity_available")
        private int quantityAvailable;

        @Column(name = "last_updated", updatable = false, insertable = false)
        private Timestamp lastUpdated;

        public boolean isLowStock(int threshold) {
            return quantityAvailable < threshold;
        }

    }
