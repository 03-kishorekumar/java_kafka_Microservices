package com.example.order_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private Integer quantity;
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist         // method just before entity is inserted into database
    public void prePersist() {
        createdAt = LocalDateTime.now();        // Auto-set timestamp on save
    }
}
