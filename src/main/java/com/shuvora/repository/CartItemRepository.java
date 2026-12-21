package com.shuvora.repository;

import com.shuvora.entity.Cart;
import com.shuvora.entity.CartItem;
import com.shuvora.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);
}
