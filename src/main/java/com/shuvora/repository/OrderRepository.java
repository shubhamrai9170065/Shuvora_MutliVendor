package com.shuvora.repository;

import com.shuvora.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long>{
    List<Order> findByUser_UserId(Long userId);
    List<Order> findBySeller_SellerId(Long sellerId);
}
