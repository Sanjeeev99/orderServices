package com.order_management.order_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.order_management.order_service.Entities.Products;

@FeignClient(name = "product-service")
public interface ProductClient {

	@GetMapping("/products/{id}")
	
	
	Products getProduct(@PathVariable Long id);
		// TODO Auto-generated method stub
		
	
}
