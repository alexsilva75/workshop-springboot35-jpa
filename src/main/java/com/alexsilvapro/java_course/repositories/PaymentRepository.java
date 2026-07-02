package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{
    
}
