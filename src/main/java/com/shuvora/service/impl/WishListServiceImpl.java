package com.shuvora.service.impl;

import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.entity.WishList;
import com.shuvora.repository.WishListRepository;
import com.shuvora.service.WishListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WishListServiceImpl implements WishListService {

    private final WishListRepository wishListRepository;

    @Override
    public WishList createWishList(User user) {
        WishList wishList = new WishList();
        wishList.setUser(user);

        return wishListRepository.save(wishList);
    }

    @Override
    public WishList getWishListByUserId(User user) {
        WishList wishList =  wishListRepository.findByUser_UserId(user.getUserId());
        if(wishList == null){
            wishList = this.createWishList(user);
        }
        return wishList;
    }

    @Override
    public WishList addProductToWishList(User user, Product product) {
        WishList wishList = getWishListByUserId(user);
        if(wishList.getProducts().contains(product)){
            wishList.getProducts().remove(product);
        } else{
            wishList.getProducts().add(product);
        }
        return wishListRepository.save(wishList);
    }
}
