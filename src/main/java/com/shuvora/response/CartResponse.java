package com.shuvora.response;

import com.shuvora.entity.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CartResponse {
    private Long cartId;
    private List<CartItemResponse> cartItems;
    private User user;
    private String couponCode;
    private Double discount;
    private Integer totalItem;
    private Double totalMrpPrice;
    private Integer totalSellingPrice;
}
