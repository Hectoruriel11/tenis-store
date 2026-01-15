package com.tenis.store.service;

import com.tenis.store.model.Inventory;
import com.tenis.store.model.Product;
import com.tenis.store.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    // Consultar stock
    public Inventory getStock(Product product, String color, String size) {
        return inventoryRepository
                .findByProductAndColorAndSize(product, color, size)
                .orElse(null);
    }

    // Descontar stock
    public void discountStock(Product product, String color, String size, int quantity) {
        Inventory inventory = getStock(product, color, size);

        if (inventory == null) {
            throw new RuntimeException("No hay inventario para este producto / talla / color");
        }

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException("Stock insuficiente");
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);
        inventoryRepository.save(inventory);
    }
}

