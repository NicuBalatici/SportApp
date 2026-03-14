package com.example.sportapp.repository;

import com.example.sportapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This empty interface automatically gives us the power to save(), delete(), and find() users!
}