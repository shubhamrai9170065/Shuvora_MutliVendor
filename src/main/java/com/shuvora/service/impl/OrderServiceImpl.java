package com.shuvora.service.impl;

import com.shuvora.domain.OrderStatus;
import com.shuvora.domain.PaymentStatus;
import com.shuvora.entity.*;
import com.shuvora.exceptions.OrderException;
import com.shuvora.exceptions.SellerException;
import com.shuvora.repository.AddressRepository;
import com.shuvora.repository.OrderItemRepository;
import com.shuvora.repository.OrderRepository;
import com.shuvora.service.OrderService;
import com.shuvora.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final AddressRepository addressRepository;
    private final OrderItemRepository orderItemRepository;
    private final SellerService sellerService;

    @Override
    public Set<Order> createOrder(User user, Address shippingAddress, Cart cart) throws OrderException, SellerException {

        if (cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        user.getAddresses().add(shippingAddress);

        Address address = addressRepository.save(shippingAddress);

        Map<Long, List<CartItem>> itemsBySellers =
                cart.getCartItems().stream()
                        .collect(Collectors.groupingBy(
                                item -> item.getProduct()
                                        .getSeller().getSellerId()
                        ));

        Set<Order> orders = new HashSet<>();

        for (Map.Entry<Long, List<CartItem>> entry :
                itemsBySellers.entrySet()) {

            Long sellerId = entry.getKey();
            List<CartItem> cartItems = entry.getValue();

            Seller seller = sellerService.getSellerById(sellerId);

            double totalMrpPrice = cartItems.stream()
                    .mapToInt(CartItem::getMrpPrice)
                    .sum();

            int totalSellingPrice = cartItems.stream()
                    .mapToInt(CartItem::getSellingPrice)
                    .sum();

            int totalItems = cartItems.stream()
                    .mapToInt(CartItem::getQuantity)
                    .sum();

            Order createdOrder = new Order();

            createdOrder.setOrderId(UUID.randomUUID().toString());
            createdOrder.setUser(user);
            createdOrder.setSeller(seller);
            createdOrder.setTotalMrpPrice(totalMrpPrice);
            createdOrder.setTotalSellingPrice(totalSellingPrice);
            createdOrder.setTotalItem(totalItems);
            createdOrder.setShippingAddress(address);
            createdOrder.setOrderStatus(OrderStatus.PENDING);

            createdOrder.getPaymentDetails()
                    .setPaymentStatus(PaymentStatus.PENDING);

            for (CartItem cartItem : cartItems) {

                OrderItem orderItem = new OrderItem();

                orderItem.setMrpPrice(cartItem.getMrpPrice());
                orderItem.setSellingPrice(cartItem.getSellingPrice());
                orderItem.setProduct(cartItem.getProduct());
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setSize(cartItem.getSize());
                orderItem.setUserId(cartItem.getUserId());

                OrderItem savedOrderItem = orderItemRepository.save(orderItem);

                createdOrder.addOrderItem(savedOrderItem);
            }

            Order savedOrder = orderRepository.save(createdOrder);

            orders.add(savedOrder);
        }

        return orders;
    }


    @Override
    public Order findOrderById(Long id) throws OrderException {
        Order order = orderRepository.findById(id).
                orElseThrow(() -> new OrderException("Order not found for id: " + id));
        return order;
    }

    @Override
    public List<Order> userOrderHistory(Long userId) {
        return orderRepository.findByUser_UserId(userId);
    }

    @Override
    public List<Order> getSellersOrders(Long sellerId) {
        return orderRepository.findBySeller_SellerId(sellerId);
    }

    @Override
    public Order updateOrderStatus(Long orderId,OrderStatus orderStatus) throws OrderException {
        Order order = this.findOrderById(orderId);
        order.setOrderStatus(orderStatus);
        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order cancelOrder(Long orderId, User user) throws OrderException {

        Order order = findOrderById(orderId);

        if (!order.getUser().getUserId().equals(user.getUserId())) {
            throw new OrderException("You cannot cancel this order");
        }

        if (order.getOrderStatus() == OrderStatus.DELIVERED ||
                order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new OrderException("This order cannot be cancelled");
        }

        order.setOrderStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }
    @Override
    public OrderItem findOrderItemById(Long orderItemId) throws OrderException {
        return orderItemRepository.findById(orderItemId).
                orElseThrow(() -> new OrderException("OrderItem not found for id: " + orderItemId));
    }
}
