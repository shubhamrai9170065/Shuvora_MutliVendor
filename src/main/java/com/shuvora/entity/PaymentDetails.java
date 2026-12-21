
package com.shuvora.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class PaymentDetails {

    private String paymentId;

    private String razorPayPaymentLinkId;

    private String razorPayPaymentLinkReferenceId;

    private String razorPayPaymentLinkStatus;

    private String razorPayPaymentId;
}
