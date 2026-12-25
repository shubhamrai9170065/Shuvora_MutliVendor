package com.shuvora.controller;

import com.shuvora.entity.CartItem;
import com.shuvora.entity.User;
import com.shuvora.response.ApiResponse;
import com.shuvora.service.CartItemService;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart/item")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;
    private final UserService userService;
    @DeleteMapping("/item/{cartItemId}")
    public ResponseEntity<ApiResponse> deleteCartItem(@RequestHeader("Authorization") String jwt, @PathVariable Long cartItemId) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        cartItemService.removeCartItem(user.getUserId(), cartItemId);
        ApiResponse res = new ApiResponse();
        res.setMessage("Item deleted from cart successfully: true");
        return new ResponseEntity(res, HttpStatus.ACCEPTED);
    }

    @PutMapping("/item/{cartItemId}")
    public ResponseEntity<CartItem> updateCartItem(@PathVariable Long cartItemId,
                                                   @RequestHeader("Authorization") String jwt,
                                                   @RequestBody CartItem cartItem) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        CartItem updateCartItem = null;
        if(cartItem.getQuantity() > 0){
            updateCartItem = cartItemService.updateCartItem(user.getUserId(),cartItemId,cartItem);
        }
        return new ResponseEntity<>(updateCartItem, HttpStatus.ACCEPTED);
    }
}
