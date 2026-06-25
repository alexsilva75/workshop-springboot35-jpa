package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
    
}
