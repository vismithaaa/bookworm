package com.bookworm.bookworm.service;

import com.bookworm.bookworm.entity.User;

public interface UserService {

    User register(User user);
    User findByUsernameOrEmail(String value);
}
