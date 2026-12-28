
package com.shuvora.service.impl;

import com.shuvora.entity.Category;
import com.shuvora.entity.Product;
import com.shuvora.entity.Seller;
import com.shuvora.exceptions.ProductException;
import com.shuvora.repository.CategoryRepository;
import com.shuvora.repository.ProductReposistory;
import com.shuvora.request.CreateProductRequest;
import com.shuvora.service.ProductService;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductReposistory productReposistory;
    private final CategoryRepository categoryRepository;

    // ================= CREATE PRODUCT =================

    @Override
    @Transactional
    public Product createProduct(
            CreateProductRequest request,
            Seller seller) {

        if (seller == null) {
            throw new IllegalArgumentException("Seller is required.");
        }

        if (request.getMrpPrice() == null ||
                request.getSellingPrice() == null) {
            throw new IllegalArgumentException(
                    "MRP price and selling price are required."
            );
        }

        // Category level 1
        Category category1 = getOrCreateCategory(
                request.getCategory1(), 1, null
        );

        // Category level 2
        Category category2 = getOrCreateCategory(
                request.getCategory2(), 2, category1
        );

        // Category level 3
        Category category3 = getOrCreateCategory(
                request.getCategory3(), 3, category2
        );

        // Calculate discount
        int discountPercent = calculateDiscountPercentage(
                request.getMrpPrice(),
                request.getSellingPrice()
        );

        Product product = new Product();

        product.setSeller(seller);
        product.setCategory(category3);

        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());

        product.setMrpPrice(request.getMrpPrice());
        product.setSellingPrice(request.getSellingPrice());
        product.setDiscountPercent(discountPercent);

        product.setQuantity(request.getQuantity());
        product.setColor(request.getColor());
        product.setImages(
                request.getImages() == null
                        ? new ArrayList<>()
                        : new ArrayList<>(request.getImages())
        );

        product.setSize(request.getSizes());
        product.setCreatedAt(LocalDateTime.now());

        return productReposistory.save(product);
    }

    // ================= CATEGORY HELPER =================

    private Category getOrCreateCategory(
            String categoryId,
            int level,
            Category parentCategory) {

        if (categoryId == null || categoryId.isBlank()) {
            throw new IllegalArgumentException(
                    "Category is required for level " + level
            );
        }

        Category category =
                categoryRepository.findByCategoryId(categoryId);

        if (category == null) {

            category = new Category();

            category.setCategoryId(categoryId);
            category.setLevel(level);
            category.setParentCategory(parentCategory);

            return categoryRepository.save(category);
        }

        // Validate category level
        if (!Integer.valueOf(level).equals(category.getLevel())) {
            throw new IllegalArgumentException(
                    "Invalid category level: " + categoryId
            );
        }

        // Validate parent category
        if (level > 1) {

            Category existingParent = category.getParentCategory();

            if (existingParent == null ||
                    !existingParent.getCategoryId()
                            .equals(parentCategory.getCategoryId())) {

                throw new IllegalArgumentException(
                        "Invalid parent category for: " + categoryId
                );
            }
        }

        return category;
    }

    // ================= DISCOUNT CALCULATION =================

    public int calculateDiscountPercentage(
            double mrpPrice,
            double sellingPrice) {

        if (mrpPrice <= 0) {
            throw new IllegalArgumentException(
                    "MRP price must be greater than 0."
            );
        }

        if (sellingPrice < 0) {
            throw new IllegalArgumentException(
                    "Selling price cannot be negative."
            );
        }

        if (sellingPrice > mrpPrice) {
            throw new IllegalArgumentException(
                    "MRP price must be greater than or equal to selling price."
            );
        }

        double discount =
                ((mrpPrice - sellingPrice) / mrpPrice) * 100;

        return (int) discount;
    }

    // ================= DELETE PRODUCT =================

    @Override
    @Transactional
    public void deleteProduct(Long productId) throws ProductException {

        Product product = findProductById(productId);

        productReposistory.delete(product);
    }

    // ================= UPDATE PRODUCT =================

    @Override
    @Transactional
    public Product updateProduct(
            Long productId,
            Product updatedProduct) throws ProductException {

        Product existingProduct = findProductById(productId);

        if (updatedProduct.getTitle() != null) {
            existingProduct.setTitle(updatedProduct.getTitle());
        }

        if (updatedProduct.getDescription() != null) {
            existingProduct.setDescription(
                    updatedProduct.getDescription()
            );
        }

        if (updatedProduct.getMrpPrice() != null) {
            existingProduct.setMrpPrice(
                    updatedProduct.getMrpPrice()
            );
        }

        if (updatedProduct.getSellingPrice() != null) {
            existingProduct.setSellingPrice(
                    updatedProduct.getSellingPrice()
            );
        }

        existingProduct.setDiscountPercent(
                calculateDiscountPercentage(
                        existingProduct.getMrpPrice(),
                        existingProduct.getSellingPrice()
                )
        );

        if (updatedProduct.getQuantity() != null) {
            existingProduct.setQuantity(
                    updatedProduct.getQuantity()
            );
        }

        if (updatedProduct.getColor() != null) {
            existingProduct.setColor(updatedProduct.getColor());
        }

        if (updatedProduct.getSize() != null) {
            existingProduct.setSize(updatedProduct.getSize());
        }

        if (updatedProduct.getImages() != null) {
            existingProduct.setImages(
                    new ArrayList<>(updatedProduct.getImages())
            );
        }

        return productReposistory.save(existingProduct);
    }

    // ================= FIND PRODUCT BY ID =================

    @Override
    public Product findProductById(Long productId)
            throws ProductException {

        return productReposistory.findById(productId)
                .orElseThrow(() ->
                        new ProductException(
                                "Product not found with id: " + productId
                        )
                );
    }

    // ================= SEARCH ALL PRODUCTS =================

    @Override
    public List<Product> searchProduct(String query) {

        return productReposistory.searchProduct(query);
    }

    // ================= GET PRODUCTS BY SELLER =================

    @Override
    public List<Product> getProductBySellerId(Long sellerId)
            throws ProductException {

        List<Product> products =
                productReposistory.findBySeller_SellerId(sellerId);

        if (products.isEmpty()) {
            throw new ProductException(
                    "No product found for seller id: " + sellerId
            );
        }

        return products;
    }

    // ================= FILTER, SORT AND PAGINATION =================

    @Override
    public Page<Product> getAllProducts(
            String category,
            String brand,
            String color,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer pageNo) {

        // Validate price range
        if (minPrice != null && maxPrice != null
                && minPrice > maxPrice) {

            throw new IllegalArgumentException(
                    "Minimum price cannot be greater than maximum price."
            );
        }

        // Validate discount
        if (minDiscount != null &&
                (minDiscount < 0 || minDiscount > 100)) {

            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100."
            );
        }

        // Dynamic filtering
        Specification<Product> specification =
                (root, query, criteriaBuilder) -> {

                    List<Predicate> predicates = new ArrayList<>();

                    // Category filter
                    if (category != null && !category.isBlank()) {

                        Join<Product, Category> categoryJoin =
                                root.join("category");

                        predicates.add(
                                criteriaBuilder.equal(
                                        categoryJoin.get("categoryId"),
                                        category
                                )
                        );
                    }

                    // Color filter
                    if (color != null && !color.isBlank()) {

                        predicates.add(
                                criteriaBuilder.equal(
                                        root.get("color"),
                                        color
                                )
                        );
                    }

                    // Size filter
                    if (sizes != null && !sizes.isBlank()) {

                        predicates.add(
                                criteriaBuilder.equal(
                                        root.get("size"),
                                        sizes
                                )
                        );
                    }

                    // Minimum price
                    if (minPrice != null) {

                        predicates.add(
                                criteriaBuilder.greaterThanOrEqualTo(
                                        root.<Double>get("sellingPrice"),
                                        minPrice.doubleValue()
                                )
                        );
                    }

                    // Maximum price
                    if (maxPrice != null) {

                        predicates.add(
                                criteriaBuilder.lessThanOrEqualTo(
                                        root.<Double>get("sellingPrice"),
                                        maxPrice.doubleValue()
                                )
                        );
                    }

                    // Minimum discount
                    if (minDiscount != null) {

                        predicates.add(
                                criteriaBuilder.greaterThanOrEqualTo(
                                        root.<Integer>get("discountPercent"),
                                        minDiscount
                                )
                        );
                    }

                    // Stock filter
                    if (stock != null && !stock.isBlank()) {

                        if (stock.equalsIgnoreCase("in_stock")) {

                            predicates.add(
                                    criteriaBuilder.greaterThan(
                                            root.<Integer>get("quantity"),
                                            0
                                    )
                            );

                        } else if (stock.equalsIgnoreCase("out_of_stock")) {

                            predicates.add(
                                    criteriaBuilder.or(
                                            criteriaBuilder.lessThanOrEqualTo(
                                                    root.<Integer>get("quantity"),
                                                    0
                                            ),
                                            criteriaBuilder.isNull(
                                                    root.get("quantity")
                                            )
                                    )
                            );
                        }
                    }

                    /*
                     * Brand filter is not implemented because
                     * Product entity currently has no brand field.
                     */

                    return criteriaBuilder.and(
                            predicates.toArray(new Predicate[0])
                    );
                };

        // ================= PAGINATION =================

        int pageNumber = 0;

        if (pageNo != null) {

            try {
                pageNumber = pageNo;

                if (pageNumber < 0) {
                    throw new IllegalArgumentException(
                            "Page number cannot be negative."
                    );
                }

            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException(
                        "Page number must be a valid integer."
                );
            }
        }

        int pageSize = 10;

        // ================= SORTING =================

        Pageable pageable;

        if (sort != null && !sort.isBlank()) {

            switch (sort.toLowerCase()) {

                case "price_low":

                    pageable = PageRequest.of(
                            pageNumber,
                            pageSize,
                            Sort.by(
                                    "sellingPrice"
                            ).ascending()
                    );
                    break;

                case "price_high":

                    pageable = PageRequest.of(
                            pageNumber,
                            pageSize,
                            Sort.by(
                                    Sort.Direction.DESC,
                                    "sellingPrice"
                            )
                    );
                    break;

                case "newest":

                    pageable = PageRequest.of(
                            pageNumber,
                            pageSize,
                            Sort.by(
                                    Sort.Direction.DESC,
                                    "createdAt"
                            )
                    );
                    break;

                case "discount":

                    pageable = PageRequest.of(
                            pageNumber,
                            pageSize,
                            Sort.by(
                                    Sort.Direction.DESC,
                                    "discountPercent"
                            )
                    );
                    break;

                default:

                    pageable = PageRequest.of(
                            pageNumber,
                            pageSize,
                            Sort.unsorted()
                    );
                    break;
            }

        } else {

            pageable = PageRequest.of(
                    pageNumber,
                    pageSize,
                    Sort.unsorted()
            );
        }

        // Return filtered and paginated products
        return productReposistory.findAll(
                specification,
                pageable
        );
    }
}
