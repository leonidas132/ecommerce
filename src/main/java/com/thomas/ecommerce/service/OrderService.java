package com.thomas.ecommerce.service;

import com.thomas.ecommerce.model.*;
import com.thomas.ecommerce.repository.OrderRepository;
import com.thomas.ecommerce.repository.ProductRepository;
import com.thomas.ecommerce.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, InventoryRepository inventoryRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    public Order save(Order order) {
        // Validar stock
        for (OrderItem item : order.getItems()) {
            Inventory inv = inventoryRepository.findByProductId(item.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("No stock for product " + item.getProduct().getName()));
            if (inv.getStock() < item.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + item.getProduct().getName());
            }
            inv.setStock(inv.getStock() - item.getQuantity());
            inventoryRepository.save(inv);
        }
        return orderRepository.save(order);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
