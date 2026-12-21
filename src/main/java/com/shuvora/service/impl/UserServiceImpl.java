package com.shuvora.service.impl;

import com.shuvora.config.JwtProvider;
import com.shuvora.entity.User;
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
    public User findUserByJwtToken(String token) throws Exception {
        String email = jwtProvider.getEmailFromToken(token);
        return this.findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws Exception {

        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new Exception("User not found with emial " + email);
        }
        return user;
    }

    @Override
    @Transactional
    public void deleteUserById(Long id) throws Exception {
        User user = userRepository.findById(id).orElseThrow(() -> new Exception("User not found for id: " + id));
        userRepository.delete(user);
        return;
    }
}
