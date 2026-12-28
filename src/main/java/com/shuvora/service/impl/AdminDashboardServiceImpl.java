package com.shuvora.service.impl;

import com.shuvora.domain.AccountStatus;
import com.shuvora.domain.OrderStatus;
import com.shuvora.domain.User_Roles;
import com.shuvora.repository.OrderRepository;
import com.shuvora.repository.ProductReposistory;
import com.shuvora.repository.SellerRepository;
import com.shuvora.repository.UserRepository;
import com.shuvora.response.AdminDashboardResponse;
import com.shuvora.service.AdminDashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashBoardService {

    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;
    private final ProductReposistory productRepository;
    private final OrderRepository orderRepository;

    @Transactional(readOnly = true)
    public AdminDashboardResponse getDashboardData() {

        long totalCustomers =
                userRepository.countByRole(User_Roles.ROLE_CUSTOMER);

        long totalSellers =
                sellerRepository.count();

        long activeSellers =
                sellerRepository.countByAccountStatus(AccountStatus.ACTIVE);

        long pendingSellers =
                sellerRepository.countByAccountStatus(
                        AccountStatus.PENDING_VERIFICATION
                );

        long totalProducts = productRepository.count();

        long totalOrders = orderRepository.count();

        long pendingOrders =
                orderRepository.countByOrderStatus(OrderStatus.PENDING);

        long placedOrders =
                orderRepository.countByOrderStatus(OrderStatus.PLACED);

        long confirmedOrders =
                orderRepository.countByOrderStatus(OrderStatus.CONFIRMED);

        long shippedOrders =
                orderRepository.countByOrderStatus(OrderStatus.SHIPPED);

        long deliveredOrders =
                orderRepository.countByOrderStatus(OrderStatus.DELIVERED);

        long cancelledOrders =
                orderRepository.countByOrderStatus(OrderStatus.CANCELLED);

        long totalOrderValue =
                orderRepository.getTotalOrderValue();

        return new AdminDashboardResponse(
                totalCustomers,
                totalSellers,
                activeSellers,
                pendingSellers,
                totalProducts,
                totalOrders,
                pendingOrders,
                placedOrders,
                confirmedOrders,
                shippedOrders,
                deliveredOrders,
                cancelledOrders,
                totalOrderValue
        );
    }
}