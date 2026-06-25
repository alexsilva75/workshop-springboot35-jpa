package com.alexsilvapro.java_course.resources;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsilvapro.java_course.entities.Category;
import com.alexsilvapro.java_course.services.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(value = "/categories")
public class CategoryResource {
    private final CategoryService categoryService;


    public CategoryResource(CategoryService categoryService){
        this.categoryService = categoryService;
    }


    
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    @GetMapping
    public ResponseEntity<List<Category>> findAll(){
        List<Category> list = this.categoryService.findAll();

        return ResponseEntity.ok(list);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Category> findById(@PathVariable Long id){
        Category category = this.categoryService.findById(id);

        return ResponseEntity.ok(category);
    }
}
