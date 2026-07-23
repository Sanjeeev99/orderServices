package com.order_management.user_service.controller;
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

import com.order_management.user_service.Controller.UserController;
import com.order_management.user_service.Entity.User;
import com.order_management.user_service.repo.UserRepository;

@ExtendWith(MockitoExtension.class)

public class UserControllerTest {
	
	 @Mock
	    private UserRepository productRepository;

	    @InjectMocks
	    private UserController productController;
	    
	    @Test
	    void testGetUser() {

	        User user = new User();
	        user.setId(1L);
	        user.setName("Laptop");
	  //      user.setPrice(50000);

	        when(productRepository.findById(1L))
	                .thenReturn(Optional.of(user));

	        User result = productController.getUser(1L);

	        assertNotNull(result);
	        assertEquals("Laptop", result.getName());
	    //    assertEquals(50000, result.getPrice());

	        verify(productRepository).findById(1L);
	    }
	    
	    @Test
	    void testGetUserNotFound() {

	        when(productRepository.findById(100L))
	                .thenReturn(Optional.empty());

	        User result = productController.getUser(100L);

	        assertNull(result);

	        verify(productRepository).findById(100L);
	    }


}
