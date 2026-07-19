package com.order_management.order_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.order_management.order_service.Entities.Orders;
import com.order_management.common.events.InventoryFailedEvent;
import com.order_management.common.events.InventoryReleasedEvent;
import com.order_management.common.events.InventoryReservedEvent;
//import com.order_management.order_service.kafka.KafkaProducerService;
import com.order_management.order_service.repo.OrderRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class KafkaConsumerService {

	
	private static final Logger logger =
	        LoggerFactory.getLogger(KafkaConsumerService.class);
    @Autowired
    private OrderRepository orderRepository;
    
    private KafkaProducerService kafkaProducerService;

    @KafkaListener(topics = "inventory-reserved", groupId = "order-group")
    public void inventoryReserved(InventoryReservedEvent event) {

        Orders order = orderRepository.findById(event.getOrderId()).orElse(null);

        if (order != null) {

            order.setOrderStatus("CONFIRMED");

            orderRepository.save(order);

            logger.info("Order Confirmed");
        }
    }

    @KafkaListener(topics = "inventory-failed", groupId = "order-group")
    public void inventoryFailed(InventoryFailedEvent event) {

        Orders order = orderRepository.findById(event.getOrderId()).orElse(null);

        if (order != null) {

            order.setOrderStatus("CANCELLED");

            orderRepository.save(order);

            logger.info("Order Cancelled");
        }
    }
    
    @KafkaListener(topics = "inventory-released", groupId = "order-group")
    public void inventoryFailed(InventoryReleasedEvent event) {

        Orders order = orderRepository.findById(event.getOrderId()).orElse(null);

        if (order != null) {

            order.setOrderStatus("CANCELLED");

            orderRepository.save(order);

            logger.info("Order Cancelled beacause inventory released");
            
            
			kafkaProducerService.orderCancelled();
        }
    }
}