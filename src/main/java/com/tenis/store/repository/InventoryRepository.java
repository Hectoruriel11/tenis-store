package com.tenis.store.repository;

import com.tenis.store.model.Inventory;
import com.tenis.store.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProductAndColorAndSize(
            Product product,
            String color,
            String size
    );
}
