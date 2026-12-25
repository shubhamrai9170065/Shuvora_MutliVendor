package com.shuvora.controller;

import com.shuvora.domain.OrderStatus;
import com.shuvora.entity.Order;
import com.shuvora.entity.Seller;
import com.shuvora.entity.User;
import com.shuvora.exceptions.OrderException;
import com.shuvora.exceptions.SellerException;
import com.shuvora.service.OrderService;
import com.shuvora.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers/orders")
@RequiredArgsConstructor
public class SellerOrderController {
    private final OrderService orderService;
    private final SellerService sellerService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllSellerOrders(@RequestHeader("Authorization") String jwt) throws SellerException {
        Seller seller  = sellerService.getSellerProfile(jwt);
        List<Order> orders = orderService.getSellersOrders(seller.getSellerId());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @PatchMapping("{orderId}/status/{orderStatus}")
    public ResponseEntity<Order> updateSellerOrder(@RequestHeader("Authorization") String jwt,
                                                   @PathVariable Long orderId,
                                                   @PathVariable OrderStatus orderStatus) throws OrderException {

        Order order = orderService.updateOrderStatus(orderId,orderStatus);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }
}
