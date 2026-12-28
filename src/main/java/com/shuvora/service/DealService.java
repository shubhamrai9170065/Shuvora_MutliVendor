package com.shuvora.service;

import com.shuvora.entity.Deal;
import com.shuvora.exceptions.DealNotFoundException;
import com.shuvora.request.CreateDealRequest;
import com.shuvora.request.UpdateDealRequest;

import java.util.List;

public interface DealService {
    List<Deal> getDeals();
    Deal createDeals(CreateDealRequest createDealRequest);
    Deal updateDeals(UpdateDealRequest updateDealRequest) throws DealNotFoundException;
    void deleteDeals(Long id) throws DealNotFoundException;

}
