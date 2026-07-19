package com.order_management.payment_service.feign;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import com.order_management.payment_service.entity.Orders;
import com.order_management.common.dto.OrderResponse;

@FeignClient(name = "order-service")
public interface OrderClient {

	@GetMapping("/orders/{id}")
	
	
	OrderResponse getOrderById(@PathVariable Long id);
		// TODO Auto-generated method stub
		
	
}
