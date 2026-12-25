package com.shuvora.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class PaymentLinkResponse {
    private String paymentLinkUrl;
    private String paymentLinkId;
}
