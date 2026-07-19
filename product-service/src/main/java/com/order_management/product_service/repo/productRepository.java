package com.order_management.product_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order_management.product_service.Entitys.Products;


@Repository
public interface productRepository extends JpaRepository<Products, Long> {
	
	

}
