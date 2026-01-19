package com.bookworm.bookworm.repository;

import com.bookworm.bookworm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByUsername(String username);
    boolean existsByEmailId(String emailId);

    Optional<User> findByUsername(String username);
    Optional<User> findByEmailId(String emailId);



}
