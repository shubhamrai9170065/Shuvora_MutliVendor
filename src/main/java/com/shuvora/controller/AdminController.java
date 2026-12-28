package com.shuvora.controller;

import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.HomeCategory;
import com.shuvora.entity.Seller;
import com.shuvora.request.CreateHomeCategoryRequest;
import com.shuvora.request.UpdateHomeCategoryRequest;
import com.shuvora.service.HomeCategoryService;
import com.shuvora.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final SellerService sellerService;
    private final HomeCategoryService homeCategoryService;

    @PatchMapping("/sellers/{id}/status/{status}")
    public ResponseEntity<Seller> updateSellerStatus(@PathVariable Long id, @PathVariable AccountStatus status) throws Exception {
        Seller updatedSeller = sellerService.updateSellerAccountStatus(id, status);
        return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
    }

    @GetMapping("/home-category")
    public ResponseEntity<List<HomeCategory>> getAllHomeCategories() {
        List<HomeCategory> homeCategory = homeCategoryService.getAllHomeCategories();
        return new ResponseEntity<>(homeCategory, HttpStatus.OK);
    }

    @PatchMapping("/home-category/{id}")
    public ResponseEntity<HomeCategory> updateHomeCategory(@PathVariable Long id, @RequestBody UpdateHomeCategoryRequest updateHomeCategoryRequest) throws Exception {
        HomeCategory updatedHomeCategory = homeCategoryService.updateHomeCategory(updateHomeCategoryRequest,id);
        return new ResponseEntity<>(updatedHomeCategory, HttpStatus.OK);
    }
}
