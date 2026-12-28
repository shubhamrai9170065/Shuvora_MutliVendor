package com.shuvora.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

    @Getter
    @Setter
    public class CreateCouponRequest {

        @NotBlank(message = "Coupon code is required")
        private String code;

        @NotNull(message = "Discount percentage is required")
        @Min(value = 1, message = "Discount must be at least 1%")
        @Max(value = 100, message = "Discount cannot exceed 100%")
        private Integer discountPercentage;

        @NotNull(message = "Validity start date is required")
        private LocalDate validityStartDate;

        @NotNull(message = "Validity end date is required")
        private LocalDate validityEndDate;

        @NotNull(message = "Minimum order value is required")
        @PositiveOrZero(message = "Minimum order value cannot be negative")
        private Double minimumOrderValue;

        private Boolean active = true;

}
