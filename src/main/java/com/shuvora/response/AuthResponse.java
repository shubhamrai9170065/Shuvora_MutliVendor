package com.shuvora.response;

import com.shuvora.domain.User_Roles;
import com.shuvora.entity.User;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwtToken;
    private String message;
    private User_Roles role;

}
