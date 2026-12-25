package com.shuvora.repository;

import com.shuvora.entity.SellerReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerReportRepository extends JpaRepository<SellerReport, Long> {
    SellerReport findBySeller_SellerId(Long sellerId);

}
