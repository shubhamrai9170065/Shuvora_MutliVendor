package com.shuvora.controller;

import com.shuvora.entity.HomeCategory;
import com.shuvora.entity.HomePage;
import com.shuvora.request.CreateHomeCategoryRequest;
import com.shuvora.service.HomeCategoryService;
import com.shuvora.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/home/catogries")
@RequiredArgsConstructor
public class HomeCategoryController {

    private final HomeCategoryService homeCategoryService;
    private final HomeService homeService;

    @PostMapping
    public ResponseEntity<HomePage> createHomeCategory(@RequestBody List<CreateHomeCategoryRequest> createHomeCategoryRequest) {
        List<HomeCategory> category = homeCategoryService.createCategories(createHomeCategoryRequest);
        HomePage home = homeService.createHomePageData(category);
        return new ResponseEntity<>(home, HttpStatus.ACCEPTED);
    }


}
