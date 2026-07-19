package com.order_management.inventory_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.order_management.common.events.InventoryFailedEvent;
import com.order_management.common.events.InventoryReleasedEvent;
import com.order_management.common.events.InventoryReservedEvent;
//import com.order_management.inventory_service.event.OrderCreatedEvent;
import com.order_management.common.events.OrderCreatedEvent;
import com.order_management.common.events.PaymentFailedEvent;
import com.order_management.inventory_service.entity.Inventory;
import com.order_management.inventory_service.repo.InventoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class KafkaConsumerService {

	private static final Logger logger =
	        LoggerFactory.getLogger(KafkaConsumerService.class);
	@Autowired
   private InventoryRepository inventoryRepository;
	
	
	@Autowired
	private KafkaProducerService kafkaProducerService;
    @KafkaListener(
            topics = "order-created",
            groupId = "inventory-group")
    public void consume(OrderCreatedEvent event) {


        logger.info("=================================");
        logger.info("Order Received");
        logger.info("Order Id : " + event.getOrderId());
        logger.info("Product Id : " + event.getProductId());
        logger.info("Quantity : " + event.getQuantity());
        logger.info("=================================");


        Inventory inventory = inventoryRepository.findByProductId(event.getProductId());

        if(inventory == null) {
        	logger.info("out of stock");
        	return;
        }

        if (inventory.getAvailableStock() >= event.getQuantity()) {

        	inventoryRepository.save(inventory);

        	InventoryReservedEvent reservedEvent =
        	        new InventoryReservedEvent(
        	                event.getOrderId(),
        	                event.getProductId(),
        	                event.getQuantity());

        	kafkaProducerService.publishReserved(reservedEvent);

        	logger.info("Inventory Reserved");

        } else {

        	InventoryFailedEvent failedEvent =
        	        new InventoryFailedEvent(
        	                event.getOrderId(),
        	                "Stock Not Available");

        	kafkaProducerService.publishFailed(failedEvent);

        	logger.info("Inventory Failed");

        }

        // Next step:
        // Check Inventory
        // Reserve Stock
        // Publish inventory-reserved
    }
    
    @KafkaListener(
            topics = "payment-failed",
            groupId = "inventory-group")
    public void rollbackInventory(PaymentFailedEvent event) {
    	
    	logger.info("=================================");
        logger.info("Payment Failed");
        logger.info("Rolling back inventory...");
        logger.info("Order Id : " + event.getOrderId());
        logger.info("Product Id : " + event.getProductId());
        logger.info("Quantity : " + event.getQuantity());
        logger.info("=================================");
        
        Inventory inventory = inventoryRepository.findByProductId(event.getProductId());
        
        if(inventory == null) {
        	logger.info("product not found");
        	return;
        }
     // Restore stock
        inventory.setQuantity(
                inventory.getQuantity() + event.getQuantity());

        inventoryRepository.save(inventory);

        logger.info("Inventory Restored Successfully");
        
     // Publish next event
        InventoryReleasedEvent releasedEvent =
                new InventoryReleasedEvent();

        releasedEvent.setOrderId(event.getOrderId());
        releasedEvent.setProductId(event.getProductId());
        releasedEvent.setQuantity(event.getQuantity());

        kafkaProducerService.publishInventoryReleased(releasedEvent);
    }
    }

