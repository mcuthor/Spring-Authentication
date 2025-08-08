package com.spring.Authentication.repository;

import com.spring.Authentication.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // Spring Data JPA will automatically create a query to find a user by their email
    Optional<User> findByEmail(String email);
}
