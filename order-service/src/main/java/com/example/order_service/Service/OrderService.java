package com.example.order_service.Service;

import com.example.order_service.Entity.Order;
import com.example.order_service.Repository.OrderRepository;
import com.example.order_service.kafka.OrderProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j

public class OrderService {

    private final OrderRepository orderRepository;

    private final OrderProducer orderProducer;

    @Transactional      // Anything fails, rollback all changes
    public Order createOrder(Order order) {
        order.setStatus("PLACED");
        Order saved = orderRepository.save(order);

        log.info("Order saved with id {}", saved.getId());

        String event = String.format("ORDER_PLACED:id=%d,product=%s,qty=%d",saved.getId(),saved.getProductName(),saved.getQuantity());
        orderProducer.sendOrderEvent(event);

        return saved;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

}
