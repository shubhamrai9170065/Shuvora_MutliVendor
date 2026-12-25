package com.shuvora.response;

import com.shuvora.entity.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemResponse {
    private Long cartItemId;
    private Integer quantity;
    private String size;
    private Integer mrpPrice;
    private Integer sellingPrice;
}
