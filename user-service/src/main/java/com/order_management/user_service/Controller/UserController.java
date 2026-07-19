package com.order_management.user_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
//package com.order_management.user_service.controller;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order_management.user_service.Entity.User;
import com.order_management.user_service.repo.UserRepository;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserRepository userRepository;
	
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
    	return userRepository.findById(id).orElse(null);
    }
    @PostMapping
    public User saveUser(@RequestBody User user) {
    	return userRepository.save(user);
    }
    
}