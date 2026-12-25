package com.shuvora.mapper;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.response.CartItemResponse;
import com.shuvora.response.CartResponse;

import java.util.List;
import java.util.stream.Collectors;

public class CartMapper {

    // Convert Cart Entity to CartResponse DTO
    public static CartResponse toCartResponse(Cart cart) {

        CartResponse response = new CartResponse();

        response.setCartId(cart.getCartId());
        response.setCouponCode(cart.getCouponCode());
        response.setDiscount(cart.getDiscount());
        response.setTotalItem(cart.getTotalItem());
        response.setTotalMrpPrice(cart.getTotalMrpPrice());
        response.setTotalSellingPrice(cart.getTotalSellingPrice());
        response.setUser(cart.getUser());

        List<CartItemResponse> cartItems = cart.getCartItems()
                .stream()
                .map(CartMapper::toCartItemResponse)
                .toList();

        response.setCartItems(cartItems);

        return response;
    }

    // Convert CartItem Entity to CartItemResponse DTO
    private static CartItemResponse toCartItemResponse(CartItem item) {

        CartItemResponse response = new CartItemResponse();

        response.setCartItemId(item.getCartItemId());
        response.setQuantity(item.getQuantity());
        response.setSize(item.getSize());
        response.setMrpPrice(item.getMrpPrice());
        response.setSellingPrice(item.getSellingPrice());

        return response;
    }

    // Convert CartResponse DTO to Cart Entity
    public static Cart toCart(CartResponse response) {

        Cart cart = new Cart();

        cart.setCartId(response.getCartId());
        cart.setCouponCode(response.getCouponCode());
        cart.setDiscount(response.getDiscount());
        cart.setTotalItem(response.getTotalItem());
        cart.setTotalMrpPrice(response.getTotalMrpPrice());
        cart.setTotalSellingPrice(response.getTotalSellingPrice());
        cart.setUser(response.getUser());

        List<CartItem> cartItems = response.getCartItems()
                .stream()
                .map(CartMapper::toCartItem)
                .toList();

        cart.setCartItems(cartItems.stream().collect(Collectors.toSet()));

        return cart;
    }

    // Convert CartItemResponse DTO to CartItem Entity
    private static CartItem toCartItem(CartItemResponse response) {

        CartItem item = new CartItem();

        item.setCartItemId(response.getCartItemId());
        item.setQuantity(response.getQuantity());
        item.setSize(response.getSize());
        item.setMrpPrice(response.getMrpPrice());
        item.setSellingPrice(response.getSellingPrice());

        return item;
    }
}