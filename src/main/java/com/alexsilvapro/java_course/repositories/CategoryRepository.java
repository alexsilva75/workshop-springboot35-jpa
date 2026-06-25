package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
    
}
