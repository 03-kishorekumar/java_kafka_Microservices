package com.example.inventory_service.Kafka;

import com.example.inventory_service.Entity.Inventory;
import com.example.inventory_service.Repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component      // This class is a spring Bean because spring creates object automatically.
@RequiredArgsConstructor        // Automatically creates constructor for all final fields
@Slf4j          // Automatically creates logger object for class (log.error, log.info, etc.)

public class InventoryConsumer {

    private final InventoryRepository inventoryRepository;

    // @KafkaListener creates a background thread that polls Kafka continuously
    @KafkaListener(
            topics = "order-events",        // order-service publishes to this topic
            groupId = "inventory-group"     // consumer group name and kafka tracks offsets for this group
    )

    public void consumerOrderEvent(String message) // spring passes kafka message automatically
    {
        log.info("Inventory Service received Kafka event: {}",message);     // OUTPUT : Inventory Service received Kafka event: ORDER_PLACED:id=1,product=Laptop,qty=2

        if(message.startsWith("ORDER_PLACED"))          // check event type
        {
            String[] parts = message.split(",");    // OUTPUT : parts[0] = "ORDER_PLACED:id=1" parts[1] = "product=Laptop" parts[2] = "qty=2"

            String productName = parts[1].split("=")[1];    // OUTPUT : productName = "Laptop"

            int qty = Integer.parseInt(parts[2].split("=")[1]);     // OUTPUT : qty = 2

            String orderId = parts[0].split("=")[1];                // OUTPUT : orderId = "1"


            Inventory inventory = inventoryRepository
                    .findByProductName(productName)
                    .orElse(Inventory.builder()         // If product not found, create new inventory
                            .productName(productName)   // Set product name
                            .quantity(100)              // Set initial quantity as 100 units
                            .build());                  // creates new inventory object

            inventory.setQuantity(inventory.getQuantity() - qty);   // Reduce quantity by requested amount

            inventory.setLastOrderId(orderId);

            inventoryRepository.save(inventory);

            log.info("Stock updated: {} now has {} units", productName, inventory.getQuantity());

        }
    }

}
