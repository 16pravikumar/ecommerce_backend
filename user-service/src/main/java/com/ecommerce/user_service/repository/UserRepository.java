package com.ecommerce.user_service.repository;

import com.ecommerce.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{
    //Optional findByUsername(String username);

    // this is use in spring security in userDetailsService method Secuirtyconfig class
    Optional<User> findByUsername(String username);
}
