package com.bookworm.bookworm.service;

import com.bookworm.bookworm.entity.User;
import com.bookworm.bookworm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User register(User user) {

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public User findByUsernameOrEmail(String value) {

        return userRepository.findByUsername(value)
                .or(() -> userRepository.findByEmailId(value))
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
