package com.shuvora.controller;

import com.shuvora.repository.CartItemRepository;
import com.shuvora.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;
}
