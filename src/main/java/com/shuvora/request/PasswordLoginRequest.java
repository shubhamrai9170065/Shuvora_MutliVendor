package com.shuvora.request;

import lombok.Data;

@Data
public class PasswordLoginRequest {
    private String email;
    private String password;
}
