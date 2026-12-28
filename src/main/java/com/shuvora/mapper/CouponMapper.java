package com.shuvora.mapper;

import com.shuvora.entity.Coupon;
import com.shuvora.request.CreateCouponRequest;

public class CouponMapper {

    public static Coupon createCouponRequestToCoupon(CreateCouponRequest createCouponRequest) {
        Coupon coupon = new Coupon();
        coupon.setCode(createCouponRequest.getCode());
        coupon.setDiscountPercentage(createCouponRequest.getDiscountPercentage());
        coupon.setValidityStartDate(createCouponRequest.getValidityStartDate());
        coupon.setValidityEndDate(createCouponRequest.getValidityEndDate());
        coupon.setMinimumOrderValue(createCouponRequest.getMinimumOrderValue());
        return coupon;
    }
}
