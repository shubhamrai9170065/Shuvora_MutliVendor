package com.shuvora.repository;

import com.shuvora.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder,Long> {
   PaymentOrder findByPaymentLinkId(String paymentLinkId);
}
