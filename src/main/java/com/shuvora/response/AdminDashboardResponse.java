package com.shuvora.response;

public record AdminDashboardResponse(
        long totalCustomers,
        long totalSellers,
        long activeSellers,
        long pendingSellers,
        long totalProducts,
        long totalOrders,
        long pendingOrders,
        long placedOrders,
        long confirmedOrders,
        long shippedOrders,
        long deliveredOrders,
        long cancelledOrders,
        long totalOrderValue
) {
}