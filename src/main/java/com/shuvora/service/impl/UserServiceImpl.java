package com.shuvora.service.impl;

import com.shuvora.config.JwtProvider;
import com.shuvora.entity.User;
import com.shuvora.exceptions.UserException;
import com.shuvora.repository.UserRepository;
import com.shuvora.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;


    @Override
    public User findUserByJwtToken(String token) throws UserException {
        String email = jwtProvider.getEmailFromToken(token);
        return this.findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws UserException {

        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new UserException("User not found with emial " + email);
        }
        return user;
    }

    @Override
    @Transactional
    public void deleteUserById(Long id) throws UserException {
        User user = userRepository.findById(id).orElseThrow(() -> new UserException("User not found for id: " + id));
        userRepository.delete(user);
    }
}
