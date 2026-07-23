package com.order_management.order_service.test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.order_management.order_service.controller.OrderController;
import com.order_management.order_service.repo.OrderRepository;
import com.order_management.order_service.Entities.Orders;


@ExtendWith(MockitoExtension.class)
public class OrderControllerTest {
	
	@Mock
    private OrderRepository OrderRepository;

    @InjectMocks
    private OrderController OrderController;
    
    @Test
    void testGetOrderById() {

        Orders order = new Orders();
        order.setId(1L);
        order.setOrderStatus("PLACED");

        when(OrderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        Orders result = OrderController.getOrderById(1L);

        assertNotNull(result);
        assertEquals("PLACED", result.getOrderStatus());

        verify(OrderRepository).findById(1L);
    }
    

}
