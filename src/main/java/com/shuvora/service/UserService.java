package com.shuvora.service;

import com.shuvora.entity.User;

public interface UserService {
    User findUserByJwtToken(String token) throws Exception;
    User findUserByEmail(String email) throws Exception;
    void deleteUserById(Long id) throws Exception;
}
