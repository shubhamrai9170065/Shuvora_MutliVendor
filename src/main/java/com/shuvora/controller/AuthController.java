package com.shuvora.controller;

import com.shuvora.domain.User_Roles;
import com.shuvora.request.EmailLoginRequest;
import com.shuvora.request.OtpRequest;
import com.shuvora.request.PasswordLoginRequest;
import com.shuvora.request.SignUpRequest;
import com.shuvora.response.ApiResponse;
import com.shuvora.response.AuthResponse;
import com.shuvora.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> creteUserHandler(@RequestBody SignUpRequest request) {

        String jwt = authService.creatUser(request);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwtToken(jwt);
        authResponse.setMessage("User registered successfully");
        authResponse.setRole(User_Roles.ROLE_CUSTOMER);

//        return new ResponseEntity<>(authResponse, HttpStatus.OK);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/signup/signUpAndLoginOtp")
    public ResponseEntity<ApiResponse> signInUser(@RequestBody OtpRequest request) throws Exception {
        authService.sendLoginAndSingUpOTP(request.getEmail(),request.getRole());

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Otp sent successfully");

//        return new ResponseEntity<>(authResponse, HttpStatus.OK);
        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/login/email")
    public ResponseEntity<AuthResponse> logInUserWithEmail(@RequestBody EmailLoginRequest loginRequest) throws Exception {
        AuthResponse authResponse = authService.emailLogin(loginRequest);
//        return new ResponseEntity<>(authResponse, HttpStatus.OK);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/login/password")
    public ResponseEntity<AuthResponse> logInUserWithPassword(@RequestBody PasswordLoginRequest passwordLoginRequest) throws Exception {
        AuthResponse authResponse = authService.passwordLogin(passwordLoginRequest);
//        return new ResponseEntity<>(authResponse, HttpStatus.OK);
        return ResponseEntity.ok(authResponse);
    }
}
