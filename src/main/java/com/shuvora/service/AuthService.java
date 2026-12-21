package com.shuvora.service;

import com.shuvora.domain.User_Roles;
import com.shuvora.request.EmailLoginRequest;
import com.shuvora.request.PasswordLoginRequest;
import com.shuvora.request.SignUpRequest;
import com.shuvora.response.AuthResponse;

public interface AuthService {
    String creatUser(SignUpRequest request);
    String sendLoginAndSingUpOTP(String email, User_Roles role) throws Exception;
    AuthResponse emailLogin(EmailLoginRequest request) throws Exception;
    AuthResponse passwordLogin(PasswordLoginRequest request) throws Exception;

}
