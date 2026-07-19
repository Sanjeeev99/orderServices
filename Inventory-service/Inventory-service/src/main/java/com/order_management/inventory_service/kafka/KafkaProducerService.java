package com.order_management.inventory_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


import com.order_management.common.events.InventoryFailedEvent;

import com.order_management.common.events.InventoryReservedEvent;
import com.order_management.common.events.InventoryReleasedEvent;
//import com.order_management.payment_service.kafka.releasedEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class KafkaProducerService {

	private static final Logger logger =
	        LoggerFactory.getLogger(KafkaConsumerService.class);
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void publishReserved(InventoryReservedEvent event) {

        kafkaTemplate.send("inventory-reserved", event);

        logger.info("Published inventory-reserved");
    }

    public void publishFailed(InventoryFailedEvent event) {

        kafkaTemplate.send("inventory-failed", event);

        logger.info("Published inventory-failed");
    }
    
    public void publishInventoryReleased(InventoryReleasedEvent event) {

        kafkaTemplate.send("inventory-released", event);

        logger.info("inventory-released");
    }
}