package com.shuvora.request;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class AddCartItemRequest {
    private String size;
    private int quantity;
    private Long productId;
}
