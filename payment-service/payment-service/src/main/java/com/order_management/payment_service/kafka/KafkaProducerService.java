package com.order_management.payment_service.kafka;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.order_management.common.events.PaymentSuccessEvent;
import com.order_management.common.events.PaymentFailedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class KafkaProducerService {
	
	Logger logger =
			LoggerFactory.getLogger(KafkaProducerService.class);
	
	@Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
	
	public void paymentSuccess(PaymentSuccessEvent event) {

        kafkaTemplate.send("payment-success", event);

        logger.info("payment-successfully");
    }

    public void paymentFailed(PaymentFailedEvent event) {

        kafkaTemplate.send("payment-failed", event);

        logger.info("payment-failed");
    }
    
    
   

}
