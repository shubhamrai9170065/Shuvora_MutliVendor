package com.shuvora.service.impl;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import com.shuvora.entity.User;
import com.shuvora.mapper.CartMapper;
import com.shuvora.repository.CartItemRepository;
import com.shuvora.repository.CartRepository;
import com.shuvora.response.CartResponse;
import com.shuvora.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem addCartItem(User user, Product product, String size, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Cart cart = cartRepository.findByUser_UserId(user.getUserId())
                .orElseThrow(() -> new RuntimeException(
                        "Cart not found for user: " + user.getUserId()
                ));

        CartItem existingItem =
                cartItemRepository.findByCartAndProductAndSize(cart, product, size);

        if (existingItem == null) {

            CartItem cartItem = new CartItem();

            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setUserId(user.getUserId());
            cartItem.setSize(size);
            cartItem.setQuantity(quantity);

            cartItem.setMrpPrice(product.getMrpPrice() * quantity);

            cartItem.setSellingPrice(
                    (int) (product.getSellingPrice() * quantity)
            );

            cart.getCartItems().add(cartItem);

            return cartItemRepository.save(cartItem);
        }

        existingItem.setQuantity(existingItem.getQuantity() + quantity);

        existingItem.setMrpPrice(
                product.getMrpPrice() * existingItem.getQuantity()
        );

        existingItem.setSellingPrice(
                (int) (product.getSellingPrice() * existingItem.getQuantity())
        );

        return cartItemRepository.save(existingItem);
    }

    @Override
    public CartResponse findUserCart(User user) {

        Cart cart = cartRepository.findByUser_UserId(user.getUserId())
                .orElseThrow(() -> new RuntimeException(
                        "Cart not found for user: " + user.getUserId()
                ));

        int totalPrice = 0;
        int totalDiscountedPrice = 0;
        int totalItem = 0;

        for (CartItem cartItem : cart.getCartItems()) {

            totalPrice += cartItem.getMrpPrice();
            totalDiscountedPrice += cartItem.getSellingPrice();
            totalItem += cartItem.getQuantity();
        }

        cart.setTotalMrpPrice(totalPrice);
        cart.setTotalSellingPrice(totalDiscountedPrice);
        cart.setUser(user);

        cart.setDiscount(
                calculateTotalDiscountPercent(totalPrice, totalDiscountedPrice)
        );

        cart.setTotalItem(totalItem);

        return CartMapper.toCartResponse(cart);
    }

    public int calculateTotalDiscountPercent(int mrpPrice, int sellingPrice) {

        if (mrpPrice <= 0) {
            return 0;
        }

        if (mrpPrice < sellingPrice) {
            throw new IllegalArgumentException(
                    "MrpPrice must be greater than sellingPrice"
            );
        }

        return (int) (((double) (mrpPrice - sellingPrice) / mrpPrice) * 100);
    }
}