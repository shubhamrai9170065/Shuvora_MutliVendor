package com.shuvora.service.impl;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.shuvora.domain.PaymentOrderStatus;
import com.shuvora.domain.PaymentStatus;
import com.shuvora.entity.Order;
import com.shuvora.entity.PaymentOrder;
import com.shuvora.entity.User;
import com.shuvora.exceptions.PaymentOrderException;
import com.shuvora.repository.OrderRepository;
import com.shuvora.repository.PaymentOrderRepository;
import com.shuvora.service.PaymentService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentOrderRepository paymentOrderRepository;
    private final OrderRepository orderRepository;

    @Value("${razorpay.key.id}")
    private  String apiKey;

    @Value("${razorpay.key.secret}")
    private String apiSecret;
    private final String stripeSecretKey = "adf";

    @Override
    public PaymentOrder createPaymentOrder(User user, Set<Order> orders) {
        Long amount = orders.stream().mapToLong(Order::getTotalSellingPrice).sum();
        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setAmount(amount);
        paymentOrder.setUser(user);
        paymentOrder.setOrders(orders);
        return paymentOrderRepository.save(paymentOrder);
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long paymentOrderId) throws PaymentOrderException {
        return paymentOrderRepository.findById(paymentOrderId).
                orElseThrow(()-> new PaymentOrderException("Payment order not found with id: " + paymentOrderId));
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentLinkId) throws PaymentOrderException {
        PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(paymentLinkId);
        if(paymentOrder == null){
            throw new PaymentOrderException("Payment order not found for paymentLinkId: " + paymentLinkId);
        }
        return paymentOrder;
    }

    @Override
    public boolean proceedPaymentOrder(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException {
        if (paymentOrder.getStatus() == PaymentOrderStatus.PENDING) {
            RazorpayClient razorPay = new RazorpayClient(apiKey,apiSecret);
            Payment payment = razorPay.payments.fetch(paymentId);
            String status = payment.get("status");
            if(status.equals("captured")){
                Set<Order> orders = paymentOrder.getOrders();
                for(Order order: orders){
                    order.getPaymentDetails().setPaymentStatus(PaymentStatus.COMPLETED);
                    orderRepository.save(order);
                }
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                paymentOrderRepository.save(paymentOrder);
                return true;
            }
            paymentOrder.setStatus(PaymentOrderStatus.FAILED);
            paymentOrderRepository.save(paymentOrder);
            return false;
        }
        return false;
    }
    @Override
    public PaymentLink createRazorPayPaymentLink(User user, Long amount, Long orderId) throws RazorpayException {
        amount *= 100; // we mutliply with 100 because in razorpay we required payment in paisa not in rupees

        try{
            RazorpayClient razorPay = new RazorpayClient(apiKey,apiSecret);
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount",amount);
            paymentLinkRequest.put("currency","INR");

            JSONObject customer = new JSONObject();
            customer.put("name",user.getFirstName() + " " + user.getLastName());
            customer.put("email",user.getEmail());
            customer.put("phone",user.getMobileNumber());
            paymentLinkRequest.put("customer",customer);

            JSONObject notify = new JSONObject();
            notify.put("email",true);
            notify.put("sms", true);
            paymentLinkRequest.put("notify",notify);
            paymentLinkRequest.put("callback_url","http://localhost:3000/payment-success/"+ orderId);
            paymentLinkRequest.put("callback_method","get");

            PaymentLink paymentLink = razorPay.paymentLink.create(paymentLinkRequest);
            String paymentLinkUrl = paymentLink.get("short_url");
            String paymentLinkId = paymentLink.get("id");
            return paymentLink;

        }catch(Exception e) {
            System.out.println(e.getMessage());
            throw new RazorpayException(e.getMessage());
        }
    }

    @Override
    public String createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException {
        Stripe.apiKey = stripeSecretKey;
        SessionCreateParams params = SessionCreateParams.builder().
                addAllowedPaymentMethodType(SessionCreateParams.AllowedPaymentMethodType.CARD).
                setMode(SessionCreateParams.Mode.PAYMENT).
                setSuccessUrl("http://localhost:3000/payment-success/"+ orderId).
                setCancelUrl("http://localhost:3000/payment-cancel").
                addLineItem(SessionCreateParams.LineItem.builder().setQuantity(1L).
                        setPriceData(SessionCreateParams.LineItem.PriceData.builder().setCurrency("usd").
                                setUnitAmount(amount*100)
                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder().setName("ShuVora payment").build()
                                ).build()
                        ).build()
                ).build();

        Session session = Session.create(params);
        return session.getUrl();
    }
}
