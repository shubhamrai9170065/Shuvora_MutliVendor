package com.shuvora.controller;

import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.entity.WishList;
import com.shuvora.exceptions.ProductException;
import com.shuvora.exceptions.UserException;
import com.shuvora.service.ProductService;
import com.shuvora.service.UserService;
import com.shuvora.service.WishListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/wishList")
@RequiredArgsConstructor
public class WishListController {

    private final WishListService wishListService;
    private final UserService userService;
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<WishList> getWishListByUserId(@RequestHeader("Authorization") String jwt) throws UserException {
        User user = userService.findUserByJwtToken(jwt);
        WishList wishList = wishListService.getWishListByUserId(user);
        return ResponseEntity.ok(wishList);
    }

    @PostMapping("/addProduct/{productId}")
    public ResponseEntity<WishList> updateWishList(@PathVariable Long productId,@RequestHeader String jwt) throws ProductException, UserException {
        Product product = productService.findProductById(productId);
        User user = userService.findUserByJwtToken(jwt);
        WishList wishList =  wishListService.addProductToWishList(user,product);
        return ResponseEntity.ok(wishList);
    }
}
