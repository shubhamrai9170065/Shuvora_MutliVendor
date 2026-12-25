package com.shuvora.service;

import com.shuvora.entity.Seller;
import com.shuvora.entity.SellerReport;
import com.shuvora.exceptions.SellerReportException;

public interface SellerReportService {
    SellerReport getSellerReport(Seller seller) throws SellerReportException;
    SellerReport updateSellerReport(SellerReport sellerReport) throws SellerReportException;
}
