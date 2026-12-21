package com.shuvora.controller;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.request.AddCartItemRequest;
import com.shuvora.response.ApiResponse;
import com.shuvora.service.CartItemService;
import com.shuvora.service.CartService;
import com.shuvora.service.ProductService;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final CartItemService cartItemService;
    private final UserService userService;
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Cart> findUserCart(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        Cart cart = cartService.findUserCart(user);
        return new ResponseEntity<>(cart, HttpStatus.OK);
    }

    @PutMapping("/add")
    public ResponseEntity<CartItem> addItemToCart(@RequestHeader("Authorization") String jwt, @RequestBody AddCartItemRequest addCartItemRequest) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        Product product = productService.findProductById(addCartItemRequest.getProductId());
        CartItem item = cartService.addCartItem(user, product, addCartItemRequest.getSize(), addCartItemRequest.getQuantity());
        ApiResponse res = new ApiResponse();
        res.setMessage("Item added to cart successfully: true");
        return new ResponseEntity(item, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/item/{cartItemId}")
    public ResponseEntity<ApiResponse> deleteCartItem(@RequestHeader("Authorization") String jwt, @PathVariable Long cartItemId) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        cartItemService.removeCartItem(user.getUserId(), cartItemId);
        ApiResponse res = new ApiResponse();
        res.setMessage("Item deleted from cart successfully: true");
        return new ResponseEntity(res, HttpStatus.ACCEPTED);
    }

}
