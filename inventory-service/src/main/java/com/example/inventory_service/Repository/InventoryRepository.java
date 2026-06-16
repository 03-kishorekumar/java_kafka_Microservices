package com.example.inventory_service.Repository;

import com.example.inventory_service.Entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface InventoryRepository extends JpaRepository<Inventory,Long> {

    Optional<Inventory> findByProductName(String productName);
}
