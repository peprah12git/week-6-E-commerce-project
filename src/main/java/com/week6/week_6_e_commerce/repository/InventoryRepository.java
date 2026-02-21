package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
}
