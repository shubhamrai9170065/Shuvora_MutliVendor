package com.shuvora.repository;

import com.shuvora.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductReposistory extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    List<Product> findBySeller_SellerId(Long sellerId);

    // if we don't want to create findAll method then we have extends JpaSpecificationExcecutor
//    Page<Product> findAll(Specification<Product> specification, Pageable pageable);

    @Query("""
    SELECT p FROM Product p
    JOIN p.category c
    WHERE
        LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%'))
        OR LOWER(c.name) LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    List<Product> searchProduct(@Param("query") String query);
//    List<Product> searchProduct(@Param("query") String query);

}
