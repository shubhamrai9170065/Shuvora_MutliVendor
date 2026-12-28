package com.shuvora.service.impl;

import com.shuvora.entity.Cart;
import com.shuvora.entity.Coupon;
import com.shuvora.entity.User;
import com.shuvora.exceptions.CouponNotFoundException;
import com.shuvora.mapper.CartMapper;
import com.shuvora.mapper.CouponMapper;
import com.shuvora.repository.CartRepository;
import com.shuvora.repository.CouponRepository;
import com.shuvora.repository.UserRepository;
import com.shuvora.request.CreateCouponRequest;
import com.shuvora.service.CartService;
import com.shuvora.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;
    private final CartService cartService;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    @Override
    public Cart applyCoupon(String code, Integer orderValue, User user) throws CouponNotFoundException {
        Coupon coupon = couponRepository.findByCode(code);
        Cart cart = CartMapper.toCart(cartService.findUserCart(user));
        if(coupon==null){
            throw new CouponNotFoundException("Coupon not valid");
        }
        if(user.getUsedCoupons().contains(coupon)){
            throw new CouponNotFoundException("Coupon already used");
        }

        if(orderValue < coupon.getMinimumOrderValue()){
            throw new CouponNotFoundException("Order value is too low for this coupon.Order value must be equal or greater then:  " + coupon.getMinimumOrderValue());
        }

        if(coupon.isActive() && LocalDate.now().isAfter(coupon.getValidityStartDate())  &&
                LocalDate.now().isBefore(coupon.getValidityEndDate())){
            user.getUsedCoupons().add(coupon);
            userRepository.save(user);

            Integer discountedPrice = (cart.getTotalSellingPrice() * coupon.getDiscountPercentage()) / 100;
            cart.setTotalSellingPrice(cart.getTotalSellingPrice()- discountedPrice);
            cart.setCouponCode(code);
            cartRepository.save(cart);
            return cart;
        }
        throw new CouponNotFoundException("Coupon not valid");
    }

    @Override
    public Cart removeCoupon(String code, User user) throws CouponNotFoundException {
        Coupon coupon = couponRepository.findByCode(code);
        if(coupon==null){
            throw new CouponNotFoundException("Coupon not found");
        }
        Cart cart = CartMapper.toCart(cartService.findUserCart(user));
        Integer discountPrecentage = (cart.getTotalSellingPrice() * coupon.getDiscountPercentage()) / 100;
        cart.setTotalSellingPrice(cart.getTotalSellingPrice() + discountPrecentage);
        cart.setCouponCode(null);
        return cartRepository.save(cart);
    }

    @Override
    public Coupon findCouponById(Long id) throws CouponNotFoundException {
        return couponRepository.findById(id).orElseThrow(() ->
                new CouponNotFoundException("coupon not found"));

    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Coupon createCoupon(CreateCouponRequest createCouponRequest) {
        return couponRepository.save(CouponMapper.createCouponRequestToCoupon(createCouponRequest));
    }

    @Override
    public List<Coupon> findAllCoupons() {
        return couponRepository.findAll();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCoupon(Long id) throws CouponNotFoundException {
        this.findCouponById(id);
        couponRepository.deleteById(id);
    }
}
