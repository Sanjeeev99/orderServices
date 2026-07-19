package com.order_management.payment_service.repo;
import org.springframework.data.jpa.repository.JpaRepository;
//import com.order_management.inventory_service.entity.Inventory;
import com.order_management.payment_service.entity.Payment;

public interface PaymentRepository extends JpaRepository <Payment, Long> {
	Payment findByPaymentId(Long paymentId);
}
