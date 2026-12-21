package com.shuvora.request;

import com.shuvora.domain.User_Roles;
import lombok.Data;

@Data
public class OtpRequest {
    private String email;
    private User_Roles role;
}
