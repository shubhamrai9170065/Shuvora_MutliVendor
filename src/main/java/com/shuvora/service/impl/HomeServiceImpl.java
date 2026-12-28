package com.shuvora.service.impl;

import com.shuvora.domain.HomeCategorySection;
import com.shuvora.entity.Deal;
import com.shuvora.entity.HomeCategory;
import com.shuvora.entity.HomePage;
import com.shuvora.repository.DealRepository;
import com.shuvora.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

private final DealRepository dealRepository;

    @Override
    public HomePage createHomePageData(List<HomeCategory> homeCategoryList) {
        List<HomeCategory> gridHomeCategory = homeCategoryList.stream().
                filter(category -> category.getSection() == HomeCategorySection.GRID).collect(Collectors.toList());

        List<HomeCategory> shopByHomeCategory = homeCategoryList.stream()
                .filter(category -> category.getSection() == HomeCategorySection.ELECTRIC_CATEGORIES).collect(Collectors.toList());

        List<HomeCategory> eletricalHomeCategory = homeCategoryList.stream()
                .filter(category -> category.getSection() == HomeCategorySection.ELECTRIC_CATEGORIES).collect(Collectors.toList());

        List<HomeCategory> dealsHomeCategory = homeCategoryList.stream()
                .filter(category -> category.getSection() == HomeCategorySection.DEALS).collect(Collectors.toList());

        List<Deal> createdDeals = new ArrayList<>();

        if(dealRepository.findAll().isEmpty()){
            List<Deal> deals = homeCategoryList.stream().filter(category -> category.getSection() == HomeCategorySection.DEALS).
                    map(category -> new Deal(null,10,category)).collect(Collectors.toList());
            createdDeals = dealRepository.saveAll(deals);
        } else {
            createdDeals = dealRepository.findAll();
        }
            HomePage home = new HomePage();
            home.setGrid(gridHomeCategory);
            home.setShopByCategories(shopByHomeCategory);
            home.setElectricCategories(eletricalHomeCategory);
            home.setDeals(createdDeals);
            home.setDealCategories(dealsHomeCategory);
            return home;
    }
}
