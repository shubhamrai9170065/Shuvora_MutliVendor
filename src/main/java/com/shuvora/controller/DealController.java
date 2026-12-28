package com.shuvora.controller;

import com.shuvora.entity.Deal;
import com.shuvora.exceptions.DealNotFoundException;
import com.shuvora.request.CreateDealRequest;
import com.shuvora.request.UpdateDealRequest;
import com.shuvora.response.ApiResponse;
import com.shuvora.service.DealService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/deals")
@RequiredArgsConstructor
public class DealController {

    private final DealService dealService;

    @PostMapping("/create")
    public ResponseEntity<Deal> createDeals(@RequestBody CreateDealRequest createDealRequest) throws DealNotFoundException {
        Deal deal = dealService.createDeals(createDealRequest);
        return ResponseEntity.ok(deal);
    }

    @PatchMapping("/update")
    public ResponseEntity<Deal> updateDeals(@RequestBody UpdateDealRequest updateDealRequest) throws DealNotFoundException {
        Deal deal = dealService.updateDeals(updateDealRequest);
        return ResponseEntity.ok(deal);
    }

    @GetMapping
    public ResponseEntity<List<Deal>> getAllDeals() {
        List<Deal> deals = dealService.getDeals();
        return ResponseEntity.ok().body(deals);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteDeals( @PathVariable Long id) throws DealNotFoundException {
        dealService.deleteDeals(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Deal has been deleted");
        return ResponseEntity.accepted().body(apiResponse);
    }
}
