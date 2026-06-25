package com.alexsilvapro.java_course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alexsilvapro.java_course.entities.Product;
import com.alexsilvapro.java_course.repositories.ProductRepository;


@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;


    public List<Product> findAll(){
        return this.productRepository.findAll();
    }



    public Product findById(Long id){
        Optional<Product> obj = productRepository.findById(id);
        return obj.get();

    }

}
