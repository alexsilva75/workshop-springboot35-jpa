package com.alexsilvapro.java_course.resources;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsilvapro.java_course.entities.Order;
import com.alexsilvapro.java_course.services.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(value = "/orders")
public class OrderResource {
    private final OrderService orderService;


    public OrderResource(OrderService orderService){
        this.orderService = orderService;
    }


    
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    @GetMapping
    public ResponseEntity<List<Order>> findAll(){
        List<Order> list = this.orderService.findAll();

        return ResponseEntity.ok(list);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Order> findById(@PathVariable Long id){
        Order order = this.orderService.findById(id);

        return ResponseEntity.ok(order);
    }
}
