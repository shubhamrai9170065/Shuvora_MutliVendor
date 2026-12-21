package com.shuvora.request;

import lombok.Data;

@Data
public class EmailLoginRequest {
    private String email;
    private String otp;
}
