package com.shuvora.controller;

import com.shuvora.entity.Cart;
import com.shuvora.entity.Coupon;
import com.shuvora.entity.User;
import com.shuvora.exceptions.CouponNotFoundException;
import com.shuvora.exceptions.UserException;
import com.shuvora.request.CreateCouponRequest;
import com.shuvora.service.CartService;
import com.shuvora.service.CouponService;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class AdminCouponController {

    private final CouponService couponService;
    private final UserService userService;
    private final CartService cartService;

    @PostMapping("/apply")
    public ResponseEntity<Cart> applyCoupon(@RequestParam String apply,
                                            @RequestParam String code,
                                            @RequestParam Integer orderValue,
                                            @RequestHeader("Authorization") String jwt) throws UserException, CouponNotFoundException {
        User user = userService.findUserByJwtToken(jwt);
        Cart cart;
        if(apply.equals("true")){
            cart = couponService.applyCoupon(code,orderValue,user);
        }else{
            cart = couponService.removeCoupon(code,user);
        }

        return ResponseEntity.ok(cart);
    }

    @PostMapping("/admin/create")
    public ResponseEntity<Coupon>  createCoupon(@RequestBody CreateCouponRequest createCouponRequest) throws CouponNotFoundException {
        Coupon coupon = couponService.createCoupon(createCouponRequest);
        return new ResponseEntity<>(coupon, HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<?> deleteCoupon(@PathVariable Long id) throws CouponNotFoundException {
        couponService.deleteCoupon(id);
        return ResponseEntity.ok("Coupon deleted successfully");
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<Coupon>> getAllCoupons() {
        List<Coupon> coupons = couponService.findAllCoupons();
        return ResponseEntity.ok(coupons);
    }
}
