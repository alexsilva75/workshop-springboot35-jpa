package com.alexsilvapro.java_course.resources;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsilvapro.java_course.entities.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(value = "/users")
public class UserResource {
    
    
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    @GetMapping
    public ResponseEntity<User> findAll(){
        User u = new User(1L, 
            "Alex",
            "alex@email.com", 
            "99999999",
            "123@Mudar");

            return ResponseEntity.ok().body(u);
    } 
      
}
