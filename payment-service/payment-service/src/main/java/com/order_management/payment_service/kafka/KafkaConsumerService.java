package com.order_management.payment_service.kafka;

import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.order_management.common.dto.OrderResponse;
//import com.order_management.payment_service.entity.Payment;
import com.order_management.payment_service.entity.Payment;
import com.order_management.common.events.InventoryReservedEvent;
import com.order_management.common.events.PaymentSuccessEvent;
import com.order_management.payment_service.feign.OrderClient;
import com.order_management.common.events.PaymentFailedEvent;
//import com.order_management.payment_service.kafka.KafkaProducerService;
import com.order_management.payment_service.repo.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class KafkaConsumerService {
	
	Logger logger =
			LoggerFactory.getLogger(KafkaConsumerService.class);
	
	@Autowired
	   private PaymentRepository paymentRepository;
	@Autowired
	private KafkaProducerService kafkaProducerService;
	
	@Autowired
    private OrderClient orderClient;
	
	PaymentSuccessEvent successEvent = new PaymentSuccessEvent();
	   
	   @KafkaListener(
	            topics = "inventory-reserved",
	            groupId = "payment-group")
	   public void consume(InventoryReservedEvent event) {
		   
		   try {
		   
			   logger.info("=================================");
	        logger.info("Order Received");
	        logger.info("Order Id : " + event.getOrderId());
	        logger.info("Product Id : " + event.getProductId());
	        logger.info("Quantity : " + event.getQuantity());
	        logger.info("=================================");

	        Payment payment = new Payment();

	        OrderResponse order = orderClient.getOrderById(event.getOrderId());

	     //   Payment payment = new Payment();

	        payment.setOrderId(order.getId());
	        payment.setAmount(order.getTotalPrice());
	        payment.setPaymentMethod("UPI");

	        String transactionId = UUID.randomUUID().toString();
	        payment.setTransactionId(transactionId);
//	        payment.setOrderId(event.getOrderId());
//	        payment.setAmount(event.getAmount());      // only if amount exists in the event
//	        payment.setPaymentMethod("UPI");
//	        payment.setPaymentStatus("SUCCESS");
	    //    payment.setTransactionId(UUID.randomUUID().toString());

	        
	        if (order.getTotalPrice() <= 1000) {

	            payment.setPaymentStatus("SUCCESS");

	            paymentRepository.save(payment);

	            PaymentSuccessEvent successEvent = new PaymentSuccessEvent();
	            successEvent.setOrderId(payment.getOrderId());
	            successEvent.setAmount(payment.getAmount());
	            successEvent.setTransactionId(payment.getTransactionId());

	            kafkaProducerService.paymentSuccess(successEvent);

	            logger.info("Payment Successful");
	        }
	        
	        else {
	        	
	        	payment.setPaymentStatus("FAILED");

	            paymentRepository.save(payment);

	            PaymentFailedEvent failedEvent = new PaymentFailedEvent();
	            failedEvent.setOrderId(payment.getOrderId());
	            failedEvent.setReason("Payment Failed");

	            kafkaProducerService.paymentFailed(failedEvent);

	            logger.info("Payment Failed");
	        }
	        
	        
	        

        	//logger.info("Inventory Reserved");

	        // Publish payment-success
		   
	   }
		   catch (Exception e) {

		        logger.info("============== PAYMENT ERROR ==============");
		        e.printStackTrace();
		        logger.info("===========================================");

		    }
	   }

}
