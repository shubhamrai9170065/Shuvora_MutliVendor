package com.shuvora.mapper;

import com.shuvora.entity.HomeCategory;
import com.shuvora.request.CreateHomeCategoryRequest;

public class HomeCategoryMapper {

    public static HomeCategory homeCategoryRequestToHomeCategory(CreateHomeCategoryRequest createHomeCategoryRequest){
        HomeCategory homeCategory = new HomeCategory();
        homeCategory.setName(createHomeCategoryRequest.getName());
        homeCategory.setCategory(createHomeCategoryRequest.getCategory());
        homeCategory.setImage(createHomeCategoryRequest.getImage());
        homeCategory.setSection(createHomeCategoryRequest.getSection());
        return homeCategory;
    }
}
