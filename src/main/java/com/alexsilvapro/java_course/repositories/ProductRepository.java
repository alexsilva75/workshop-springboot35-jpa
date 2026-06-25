package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
    
}
