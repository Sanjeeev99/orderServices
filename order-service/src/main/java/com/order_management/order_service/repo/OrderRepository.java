package com.order_management.order_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order_management.order_service.Entities.Orders;
@Repository
public interface OrderRepository extends JpaRepository <Orders,  Long> {

}
