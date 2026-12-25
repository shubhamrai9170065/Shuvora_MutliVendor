package com.shuvora.service;

import com.shuvora.entity.User;
import com.shuvora.exceptions.UserException;

public interface UserService {
    User findUserByJwtToken(String token) throws UserException;
    User findUserByEmail(String email) throws UserException;
    void deleteUserById(Long id) throws UserException;
}
