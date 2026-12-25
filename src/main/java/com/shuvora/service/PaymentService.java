package com.shuvora.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.shuvora.entity.Order;
import com.shuvora.entity.PaymentOrder;
import com.shuvora.entity.User;
import com.shuvora.exceptions.PaymentOrderException;
import com.shuvora.response.PaymentLinkResponse;
import com.stripe.exception.StripeException;

import java.util.Set;

public interface PaymentService {
    PaymentOrder createPaymentOrder(User user, Set<Order> orders);
    PaymentOrder getPaymentOrderById(Long paymentOrderId) throws PaymentOrderException;
    PaymentOrder getPaymentOrderByPaymentId(String paymentLinkId) throws PaymentOrderException;
    boolean proceedPaymentOrder(PaymentOrder paymentOrder,String paymentId,String paymentLinkId) throws RazorpayException;
    PaymentLink createRazorPayPaymentLink(User user,Long amount,Long orderId) throws RazorpayException;

    String createStripePaymentLink(User user,Long amount,Long orderId) throws StripeException;
}
