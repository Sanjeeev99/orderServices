package com.order_management.user_service.repo;

//package com.order_management.user_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order_management.user_service.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}