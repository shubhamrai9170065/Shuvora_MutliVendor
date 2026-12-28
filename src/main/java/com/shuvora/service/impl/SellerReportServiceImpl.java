package com.shuvora.service.impl;

import com.shuvora.entity.Seller;
import com.shuvora.entity.SellerReport;
import com.shuvora.exceptions.SellerReportException;
import com.shuvora.repository.SellerReportRepository;
import com.shuvora.service.SellerReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerReportServiceImpl implements SellerReportService {

    private final SellerReportRepository sellerReportRepository;

    @Override
    public SellerReport getSellerReport(Seller seller)
            throws SellerReportException {

        SellerReport sellerReport =
                sellerReportRepository.findBySeller_SellerId(seller.getSellerId());

        if (sellerReport == null) {
            SellerReport newSellerReport = new SellerReport();
            newSellerReport.setSeller(seller);

            return sellerReportRepository.save(newSellerReport);
        }

        return sellerReport;
    }

    @Override
    public SellerReport updateSellerReport(SellerReport sellerReport) throws SellerReportException {
        return sellerReportRepository.save(sellerReport);
    }
}
