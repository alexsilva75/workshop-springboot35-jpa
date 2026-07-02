package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.OrderItem;
import com.alexsilvapro.java_course.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK>{
    
}
