package com.shuvora.service.impl;

import com.shuvora.entity.CartItem;
import com.shuvora.entity.User;
import com.shuvora.repository.CartItemRepository;
import com.shuvora.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem) throws Exception {
        CartItem item = this.findCartItemById(cartItemId);
        User cartItemUser = item.getCart().getUser();

        if(cartItemUser.getUserId().equals(userId)){
            item.setQuantity(cartItem.getQuantity());
            item.setMrpPrice(item.getQuantity() * cartItem.getMrpPrice());
            item.setSellingPrice((int)(item.getQuantity() * item.getProduct().getSellingPrice()));
            return cartItemRepository.save(item);
        }
        throw new Exception("You can't update this cartItem");
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) throws Exception {
        CartItem item = this.findCartItemById(cartItemId);
        User user = item.getCart().getUser();
        if (!Objects.equals(item.getUserId(), user.getUserId())) {
            throw new Exception("You can't delete this cartItem");
        }
        throw new Exception("You can't delete this cartItem");
    }

    @Override
    public CartItem findCartItemById(Long cartItemId) throws Exception {
        return cartItemRepository.findById(cartItemId).orElseThrow(() ->
                new Exception("cart item not found with id: " + cartItemId));
    }
}
