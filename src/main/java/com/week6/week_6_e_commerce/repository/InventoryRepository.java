package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Inventory;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

    // getInventoryByProductId — productId is now a plain column
    Optional<Inventory> findByProductId(
            @Positive(message = "Product ID must be positive") int productId
    );

    // getAllInventory
    List<Inventory> findAllByOrderByQuantityAvailableAsc();

    // getLowStockItems
    List<Inventory> findByQuantityAvailableLessThanOrderByQuantityAvailableAsc(
            @PositiveOrZero(message = "Threshold must be zero or positive") int threshold
    );
}