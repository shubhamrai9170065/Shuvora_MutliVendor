package com.shuvora.service;

import com.shuvora.entity.HomeCategory;
import com.shuvora.exceptions.HomeCategoryException;
import com.shuvora.request.CreateHomeCategoryRequest;
import com.shuvora.request.UpdateHomeCategoryRequest;

import java.util.List;

public interface HomeCategoryService {
    HomeCategory createHomeCategory(CreateHomeCategoryRequest createHomeCategoryRequest);
    List<HomeCategory> createCategories(List<CreateHomeCategoryRequest> homeCategoryReqests);
    HomeCategory updateHomeCategory(UpdateHomeCategoryRequest updateHomeCategoryRequest, Long id) throws HomeCategoryException;
    List<HomeCategory> getAllHomeCategories();
}
