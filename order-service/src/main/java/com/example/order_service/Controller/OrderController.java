package com.example.order_service.Controller;

import com.example.order_service.Entity.Order;
import com.example.order_service.Service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Slf4j                              // Automatically creates logger object for class (log.error, log.info, etc.)
@RequiredArgsConstructor            // Automatically creates constructor for all final fields

public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)         // Returns 201 Created status (exact HTTP status code and reason should be returned to client)
    public Order createOrder(@RequestBody Order order)
    {
        log.info("Received order Request {}",order);

        return orderService.createOrder(order);
    }

    @GetMapping
    public List<Order>  getAllOrder() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id){

        return orderService.getAllOrders().stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

}
