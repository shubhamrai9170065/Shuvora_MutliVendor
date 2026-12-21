package com.shuvora.service;

import com.shuvora.entity.Product;
import com.shuvora.entity.Seller;
import com.shuvora.exceptions.ProductException;
import com.shuvora.request.CreateProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product createProduct(CreateProductRequest createProductRequest, Seller seller);

    void deleteProduct(Long productId) throws ProductException;

    Product updateProduct(Long productId, Product product) throws ProductException;

    Product findProductById(Long productId) throws ProductException;

    List<Product> searchProduct(String query);

    List<Product> getProductBySellerId(Long sellerId) throws ProductException;

    Page<Product> getAllProducts(
            String category,
            String brand,
            String color,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer pageNo);
}
