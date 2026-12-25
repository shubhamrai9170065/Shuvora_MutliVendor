package com.shuvora.service;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.response.CartResponse;

public interface CartService {
    CartItem addCartItem(User user, Product product, String size,int quantity);
    CartResponse findUserCart(User user);
}
