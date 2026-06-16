package com.example.notification_service.kafka;

import com.example.notification_service.Entity.Notification;
import com.example.notification_service.Repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationRepository notificationRepository;

    // Used to consume messages from Kafka topics (@kafkaListener).
    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )

    public void consumeOrderEvent(String message)
    {
        log.info("===========================================");

        log.info("NOTIFICATION SERVICE: New event received!");

        log.info("Event: {}", message);

        log.info("Sending customer email/SMS for: {}", message);

        log.info("===========================================");

        Notification notification = Notification.builder()      // receives the order information through Kafka events, creates a notification record,
                                                                // and stores it in its own database (notification_db).
                .message( "Order Confirmed: " + message)
                .type("ORDER_CONFIRMATION")
                .build();

        notificationRepository.save(notification);
    }


}
