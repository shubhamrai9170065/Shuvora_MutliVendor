package com.shuvora.request;

import com.shuvora.entity.Address;
import com.shuvora.entity.BankDetails;
import com.shuvora.entity.BusinessDetails;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSellerRequest {

        @NotBlank(message = "Seller name is required")
        private String sellerName;

        @NotBlank(message = "Mobile number is required")
        @Pattern(
                regexp = "^[6-9]\\d{9}$",
                message = "Enter a valid 10-digit mobile number"
        )
        private String mobile;

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email address")
        private String email;

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must contain at least 8 characters")
        private String password;

        @Valid
        @NotNull(message = "Business details are required")
        private BusinessDetails businessDetails;

        @Valid
        @NotNull(message = "Bank details are required")
        private BankDetails bankDetails;

        @Valid
        @NotNull(message = "Pickup address is required")
        private Address pickupAddress;

        @NotBlank(message = "GSTIN is required")
        private String GSTIN;

        @NotBlank(message = "Otp is required for registration")
        private String otp;
    }

