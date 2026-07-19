package com.order_management.order_service.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order_management.order_service.Entities.Orders;
import com.order_management.order_service.Entities.Products;
//import com.order_management.order_service.event.OrderCreatedEvent;
import com.order_management.order_service.feign.ProductClient;
import com.order_management.order_service.kafka.KafkaProducerService;
//import com.order_management.order_service.feign.ProductClient;
import com.order_management.order_service.repo.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import com.order_management.common.events.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private static final Logger logger =
	        LoggerFactory.getLogger(OrderController.class);
	
	@Autowired
	private KafkaProducerService kafkaProducerService;

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductClient productClient;

    @GetMapping
    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }

    @PostMapping
    public Orders saveOrder(
            @RequestBody Orders order) {

        Orders savedOrder =
                orderRepository.save(order);

        OrderCreatedEvent event =
                new OrderCreatedEvent(
                        savedOrder.getId(),
                        savedOrder.getUserId(),
                        savedOrder.getProductId(),
                        savedOrder.getQuantity());

        kafkaProducerService.publishOrderEvent(event);
        logger.info(event + " what it returns.");
        
        Products product = productClient.getProduct(order.getProductId());

        Double totalPrice = product.getPrice() * order.getQuantity();

        order.setTotalPrice(totalPrice);
        order.setOrderStatus("PLACED");

         savedOrder = orderRepository.save(order);

        return savedOrder;
    }
    
    @GetMapping("/product/{id}")
    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackOrder")
    public String getOrder(@PathVariable Long id) {

        Products product = productClient.getProduct(id);

        return "Ordered Product : " + product.getName()
                + " Price : " + product.getPrice();
    }
    @GetMapping("/{id}")
    public Orders getOrderById(@PathVariable Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    
    }
    
    

    // Fallback method
    public String fallbackOrder(Long id, Exception ex) {

        return "Product Service is down. Please try again later.";
    }
}