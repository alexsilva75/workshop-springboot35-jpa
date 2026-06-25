package com.alexsilvapro.java_course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alexsilvapro.java_course.entities.Category;
import com.alexsilvapro.java_course.repositories.CategoryRepository;


@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;


    public List<Category> findAll(){
        return this.categoryRepository.findAll();
    }



    public Category findById(Long id){
        Optional<Category> obj = categoryRepository.findById(id);
        return obj.get();

    }

}
