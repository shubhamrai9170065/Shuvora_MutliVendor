package com.shuvora.service;

import com.shuvora.entity.HomeCategory;
import com.shuvora.entity.HomePage;

import java.util.List;

public interface HomeService {
    HomePage createHomePageData(List<HomeCategory> homeCategoryList);
}
