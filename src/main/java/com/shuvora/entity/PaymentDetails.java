package com.shuvora.entity;
import com.shuvora.domain.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class PaymentDetails {

    private String paymentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;

    private String razorPayPaymentLinkId;

    private String razorPayPaymentLinkReferenceId;

    private String razorPayPaymentLinkStatus;

    private String razorPayPaymentId;
}