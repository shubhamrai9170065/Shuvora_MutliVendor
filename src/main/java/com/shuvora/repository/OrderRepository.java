package com.shuvora.repository;

import com.shuvora.domain.OrderStatus;
import com.shuvora.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long>{
    List<Order> findByUser_UserId(Long userId);
    List<Order> findBySeller_SellerId(Long sellerId);

    long countByOrderStatus(OrderStatus orderStatus);

    @Query("SELECT COALESCE(SUM(o.totalSellingPrice), 0) FROM Order o")
    Long getTotalOrderValue();
}
