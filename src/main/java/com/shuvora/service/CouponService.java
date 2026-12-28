package com.shuvora.service;

import com.shuvora.entity.Cart;
import com.shuvora.entity.Coupon;
import com.shuvora.entity.User;
import com.shuvora.exceptions.CouponNotFoundException;
import com.shuvora.request.CreateCouponRequest;

import java.util.List;

public interface CouponService {
    Cart applyCoupon(String code, Integer orderValue, User user) throws CouponNotFoundException;
    Cart removeCoupon(String code,User user) throws CouponNotFoundException;
    Coupon findCouponById(Long id) throws CouponNotFoundException;
    Coupon createCoupon(CreateCouponRequest createCouponRequest);
    List<Coupon> findAllCoupons();
    void deleteCoupon(Long id) throws CouponNotFoundException;
}
