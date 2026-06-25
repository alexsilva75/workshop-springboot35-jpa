package com.alexsilvapro.java_course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsilvapro.java_course.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{
    
}
