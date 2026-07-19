package com.order_management.order_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.order_management.common.events.OrderCreatedEvent;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(
            KafkaTemplate<String, Object> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderEvent(
            OrderCreatedEvent event) {

        kafkaTemplate.send(
                "order-created",
                event);
    }
    
    public void orderCancelled() {

        kafkaTemplate.send(
                "order-cancelled",
                "Your order has been cancelled due to payment failure."
        );

        System.out.println("Order Cancelled Message Sent");
    }
}