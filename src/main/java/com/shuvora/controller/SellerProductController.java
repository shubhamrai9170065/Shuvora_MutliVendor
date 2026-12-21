package com.shuvora.controller;

import com.shuvora.entity.Product;
import com.shuvora.entity.Seller;
import com.shuvora.exceptions.ProductException;
import com.shuvora.exceptions.SellerException;
import com.shuvora.request.CreateProductRequest;
import com.shuvora.service.ProductService;
import com.shuvora.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sellers/products")
@RequiredArgsConstructor
public class SellerProductController {

    private final ProductService productService;
    private final SellerService sellerService;

    @GetMapping
    public ResponseEntity<List<Product>> getProductBySellerId(@RequestHeader("Authorization") String jwt) throws SellerException, ProductException {
        Seller seller = sellerService.getSellerProfile(jwt);
        List<Product> products = productService.getProductBySellerId(seller.getSellerId());
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequest createProductRequest,@RequestHeader("Authorization") String jwt) throws ProductException,SellerException {
        Seller seller =  sellerService.getSellerProfile(jwt);
        Product product = productService.createProduct(createProductRequest,seller);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

}
