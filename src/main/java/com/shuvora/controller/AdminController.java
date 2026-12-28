package com.shuvora.controller;

import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.HomeCategory;
import com.shuvora.entity.Seller;
import com.shuvora.request.UpdateHomeCategoryRequest;
import com.shuvora.response.AdminDashboardResponse;
import com.shuvora.service.AdminDashBoardService;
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
    private final AdminDashBoardService adminDashboardService;

    // Admin dashboard statistics
    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {

        AdminDashboardResponse dashboard =
                adminDashboardService.getDashboardData();

        return ResponseEntity.ok(dashboard);
    }

    // Update seller account status
    @PatchMapping("/sellers/{id}/status/{status}")
    public ResponseEntity<Seller> updateSellerStatus(
            @PathVariable Long id,
            @PathVariable AccountStatus status
    ) throws Exception {

        Seller updatedSeller =
                sellerService.updateSellerAccountStatus(id, status);

        return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
    }

    // Get all home categories
    @GetMapping("/home-category")
    public ResponseEntity<List<HomeCategory>> getAllHomeCategories() {

        List<HomeCategory> categories =
                homeCategoryService.getAllHomeCategories();

        return ResponseEntity.ok(categories);
    }

    // Update home category
    @PatchMapping("/home-category/{id}")
    public ResponseEntity<HomeCategory> updateHomeCategory(
            @PathVariable Long id,
            @RequestBody UpdateHomeCategoryRequest request
    ) throws Exception {

        HomeCategory updatedCategory =
                homeCategoryService.updateHomeCategory(request, id);

        return ResponseEntity.ok(updatedCategory);
    }
}