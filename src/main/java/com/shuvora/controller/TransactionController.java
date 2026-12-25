package com.shuvora.controller;

import com.shuvora.entity.Seller;
import com.shuvora.entity.Transaction;
import com.shuvora.exceptions.SellerException;
import com.shuvora.service.SellerService;
import com.shuvora.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final SellerService sellerService;

    @GetMapping("/seller")
    public ResponseEntity<List<Transaction>> getTransactionBYSellerId(@RequestHeader("Authorization") String jwt) throws SellerException {
        Seller seller = sellerService.getSellerProfile(jwt);
        List<Transaction> transaction = transactionService.getTransactionBySellerId(seller);

//        return new ResponseEntity<>(transaction, HttpStatus.OK);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions(){
        List<Transaction> transaction = transactionService.getAllTransaction();
        return ResponseEntity.ok(transaction);
    }

}
