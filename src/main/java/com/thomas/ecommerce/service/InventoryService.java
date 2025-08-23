package com.thomas.ecommerce.service;

import com.thomas.ecommerce.model.Inventory;
import com.thomas.ecommerce.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory updateStock(Long productId, int quantity) {
        Inventory inv = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("No inventory found for product " + productId));
        inv.setStock(quantity);
        return inventoryRepository.save(inv);
    }
}