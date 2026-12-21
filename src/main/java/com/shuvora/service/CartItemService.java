package com.shuvora.service;

import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import com.shuvora.entity.User;

public interface CartItemService {
    CartItem updateCartItem(Long userId,Long cartItemId,CartItem cartItem) throws Exception;
    void removeCartItem(Long userId,Long cartItemId) throws Exception;
    CartItem findCartItemById(Long carItemId) throws Exception;
}
