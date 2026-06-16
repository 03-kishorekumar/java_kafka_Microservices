package com.example.order_service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component                 // This class is a spring Bean because spring creates object automatically.
@RequiredArgsConstructor  // Lombok: injects KafkaTemplate via constructor
@Slf4j                    // Lombok: creates log = LoggerFactory.getLogger(...)
public class OrderProducer {

    private static final String TOPIC = "order-events";             // Kafka topic name

    // key is String (partition routing), value is String (message)
    private final KafkaTemplate<String, String> kafkaTemplate;      // kafka template for sending messages

    public void sendOrderEvent(String message)
    {
        log.info("Publishing to kafka topic '{}' : '{}' ", TOPIC,message);

        // send() is asynchronous operation
        kafkaTemplate.send(TOPIC, message)
                .whenComplete((result,ex) ->{ // runs after send() operation completes and
                    // (whenComplete() handles a success or failure callbacks after msg sent)
                    if(ex!=null)
                    {
                        log.error("Failed to send Kafka message: {}", ex.getMessage());
                    }
                    else {
                        log.info("Message sent to partition {} at offset {}",
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }

}
