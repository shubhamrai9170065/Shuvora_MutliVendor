package com.shuvora.service;

import com.shuvora.entity.Order;
import com.shuvora.entity.Seller;
import com.shuvora.entity.Transaction;
import com.shuvora.exceptions.SellerException;

import java.util.List;

public interface TransactionService {
    Transaction createTransaction(Order oder) throws SellerException;
    List<Transaction> getTransactionBySellerId(Seller seller);
    List<Transaction>getAllTransaction();
}
