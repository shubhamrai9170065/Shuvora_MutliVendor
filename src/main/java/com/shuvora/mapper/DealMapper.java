package com.shuvora.mapper;

import com.shuvora.entity.Deal;
import com.shuvora.request.CreateDealRequest;

public class DealMapper {

    public static Deal createDealRequestToDeal(CreateDealRequest createDealRequest) {
        Deal deal = new Deal();
        deal.setDiscount(createDealRequest.getDiscount());
        deal.setHomeCategory(createDealRequest.getHomeCategory());
        return deal;
    }
}
