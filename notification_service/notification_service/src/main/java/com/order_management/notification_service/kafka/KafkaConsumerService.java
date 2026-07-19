package com.order_management.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.order_management.common.events.OrderCreatedEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class KafkaConsumerService {
	private static final Logger logger =
	        LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(
            topics = "payment-success",
            groupId = "notification-group")
    public void consume(
            OrderCreatedEvent event) {

        logger.info(
                "Order Received: "
                + event.getOrderId());

        logger.info(
                "Sending Email Notification...");
    }
    
    @KafkaListener(
            topics = "order-cancelled",
            groupId = "notification-group")
    public void consume(String message) {

        logger.info("Notification Received");
        logger.info(message);
    }
}