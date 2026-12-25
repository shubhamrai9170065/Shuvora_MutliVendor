package com.shuvora.service;

import com.shuvora.domain.OrderStatus;
import com.shuvora.entity.*;
import com.shuvora.exceptions.OrderException;
import com.shuvora.exceptions.SellerException;

import java.util.List;
import java.util.Set;

public interface OrderService {
    Set<Order> createOrder(User user, Address shippingAddress, Cart cart) throws OrderException, SellerException;
    Order findOrderById(Long id) throws OrderException;
    List<Order> userOrderHistory(Long userId);
    List<Order> getSellersOrders(Long sellerId);
    Order updateOrderStatus(Long orderId,OrderStatus orderStatus) throws OrderException;
    Order cancelOrder(Long orderId,User user) throws OrderException;
    OrderItem findOrderItemById(Long orderItemId) throws OrderException;
}
