package com.shuvora.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpRequest {

    private String email;
    private String firstName;
    private String lastName;
    private String mobileNum;
    private String password;
    private String otp;
}
