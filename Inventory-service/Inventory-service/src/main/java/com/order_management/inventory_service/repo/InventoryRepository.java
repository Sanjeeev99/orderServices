package com.order_management.inventory_service.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.order_management.inventory_service.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
	Inventory findByProductId(Long productId);
}
