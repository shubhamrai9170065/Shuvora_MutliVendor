package com.shuvora.service.impl;

import com.shuvora.entity.Deal;
import com.shuvora.exceptions.DealNotFoundException;
import com.shuvora.mapper.DealMapper;
import com.shuvora.repository.DealRepository;
import com.shuvora.repository.HomeCategoryRepository;
import com.shuvora.request.CreateDealRequest;
import com.shuvora.request.UpdateDealRequest;
import com.shuvora.service.DealService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final HomeCategoryRepository homeCategoryRepository;

    @Override
    public List<Deal> getDeals() {
        return dealRepository.findAll();
    }

    @Override
    public Deal createDeals(CreateDealRequest createDealRequest) {
        return dealRepository.save(DealMapper.createDealRequestToDeal(createDealRequest));
    }

    @Override
    public Deal updateDeals(UpdateDealRequest updateDealRequest) throws DealNotFoundException {
        Deal deal = dealRepository.findById(updateDealRequest.getDealId()).
                orElseThrow(() -> new DealNotFoundException("Deal not found for id: " + updateDealRequest.getDealId()));

        if(updateDealRequest.getDiscount() != null){
            deal.setDiscount(updateDealRequest.getDiscount());
        }
        if(updateDealRequest.getHomeCategory() != null){
            deal.setHomeCategory(updateDealRequest.getHomeCategory());
        }
        return dealRepository.save(deal);
    }

    @Override
    public void deleteDeals(Long id) throws DealNotFoundException {
        Deal deal = dealRepository.findById(id).orElseThrow(() -> new DealNotFoundException("No deal exist for id: " + id));
        dealRepository.delete(deal);
    }
}
