package com.shuvora.repository;

import com.shuvora.entity.WishList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishListRepository extends JpaRepository<WishList, Long> {
    WishList findByUser_UserId(Long userId);
}
