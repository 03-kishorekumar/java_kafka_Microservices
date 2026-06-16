package com.example.inventory_service.Controller;

import com.example.inventory_service.Entity.Inventory;
import com.example.inventory_service.Repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor

public class InventoryController {

    private final InventoryRepository inventoryRepository;

    @GetMapping
    public List<Inventory> getInventory() {
        return inventoryRepository.findAll();
    }

    // Before any orders are placed, need products in stock so we can create them using this endpoint or admin wants to add a new product.
    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return inventoryRepository.save(inventory);
    }
}
