package com.shuvora.service;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import com.shuvora.entity.User;

public interface CartService {
    CartItem addCartItem(User user, Product product, String size,int quantity);
    Cart findUserCart(User user);
}
