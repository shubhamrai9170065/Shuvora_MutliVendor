package com.shuvora.service;

import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.entity.WishList;

public interface WishListService {
    WishList createWishList(User user);
    WishList getWishListByUserId(User user);
    WishList addProductToWishList(User user, Product product);

}
