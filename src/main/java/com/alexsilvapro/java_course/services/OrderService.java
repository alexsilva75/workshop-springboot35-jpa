package com.alexsilvapro.java_course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alexsilvapro.java_course.entities.Order;
import com.alexsilvapro.java_course.repositories.OrderRepository;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;


    public List<Order> findAll(){
        return this.orderRepository.findAll();
    }



    public Order findById(Long id){
        Optional<Order> obj = orderRepository.findById(id);
        return obj.get();

    }

}
