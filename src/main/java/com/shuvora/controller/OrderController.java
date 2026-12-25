package com.shuvora.controller;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.shuvora.domain.PaymentMethod;
import com.shuvora.entity.*;
import com.shuvora.exceptions.OrderException;
import com.shuvora.exceptions.SellerException;
import com.shuvora.exceptions.SellerReportException;
import com.shuvora.exceptions.UserException;
import com.shuvora.mapper.CartMapper;
import com.shuvora.repository.PaymentOrderRepository;
import com.shuvora.response.CartResponse;
import com.shuvora.response.PaymentLinkResponse;
import com.shuvora.service.*;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final UserService userService;
    private final CartService cartService;
    private final SellerService sellerService;
    private final SellerReportService sellerReportService;
    private final PaymentService paymentService;
    private final PaymentOrderRepository paymentOrderRepository;

    @PostMapping
    public ResponseEntity<PaymentLinkResponse> createOrder(@RequestBody Address address,
                                                           @RequestParam PaymentMethod paymentMethod,
                                                           @RequestHeader("Authorization") String jwt) throws UserException, SellerException, OrderException, RazorpayException, StripeException {
        User user = userService.findUserByJwtToken(jwt);
        CartResponse cart = cartService.findUserCart(user);
        Set<Order> orders = orderService.createOrder(user, address, CartMapper.toCart(cart));

        PaymentOrder paymentOrder = paymentService.createPaymentOrder(user, orders);
        PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();

        if (paymentMethod.equals(PaymentMethod.RAZORPAY)){
            PaymentLink payment = paymentService.createRazorPayPaymentLink(user, paymentOrder.getAmount(),
                    paymentOrder.getPaymentOrderId());
            String paymentUrl = payment.get("short_url");
            String paymentUrlId = payment.get("id");
            paymentLinkResponse.setPaymentLinkUrl(paymentUrl);
            paymentOrder.setPaymentLinkId(paymentUrlId);
            paymentOrderRepository.save(paymentOrder);
        } else{
            String paymentUrl = paymentService.createStripePaymentLink(user, paymentOrder.getAmount(),
                    paymentOrder.getPaymentOrderId());
            paymentLinkResponse.setPaymentLinkUrl(paymentUrl);
        }

        return new ResponseEntity<>(paymentLinkResponse, HttpStatus.OK);
    }

    @GetMapping("/users")
    public ResponseEntity<List<Order>> userOrderHistory(@RequestHeader("Authorization") String jwt) throws UserException {
        User user = userService.findUserByJwtToken(jwt);
        List<Order> orders = orderService.userOrderHistory(user.getUserId());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Order> getOrderbyId(@PathVariable Long OrderId, @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        Order order = orderService.findOrderById(OrderId);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }

    @GetMapping("/item/{orderItemId}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long orderItemId, @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        OrderItem items = orderService.findOrderItemById(orderItemId);
        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<Order> cancelOrder(@PathVariable Long orderId, @RequestHeader("Authorization") String jwt) throws UserException, OrderException, SellerException, SellerReportException {
        User user = userService.findUserByJwtToken(jwt);
        Order order = orderService.cancelOrder(orderId, user);

        Seller seller = sellerService.getSellerById(order.getSeller().getSellerId());
        SellerReport report = sellerReportService.getSellerReport(seller);

        report.setCanceledOrders(report.getCanceledOrders() + 1);
        report.setTotalRefund(report.getTotalRefund() + order.getTotalSellingPrice());
        sellerReportService.updateSellerReport(report);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }
}
