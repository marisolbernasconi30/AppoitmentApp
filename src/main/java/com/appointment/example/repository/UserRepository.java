package com.appointment.example.repository;

import com.appointment.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository  extends JpaRepository<User, Long> {

    User findByUserId(Long userId);
    User findByIsActiveTrue();
    User findByIsActiveFalse();
  
}
