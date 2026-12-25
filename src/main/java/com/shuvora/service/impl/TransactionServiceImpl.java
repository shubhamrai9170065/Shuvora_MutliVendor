package com.shuvora.service.impl;

import com.shuvora.entity.Order;
import com.shuvora.entity.Seller;
import com.shuvora.entity.Transaction;
import com.shuvora.exceptions.SellerException;
import com.shuvora.repository.SellerRepository;
import com.shuvora.repository.TransactionRepository;
import com.shuvora.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final SellerRepository sellerRepository;

    @Override
    public Transaction createTransaction(Order order) throws SellerException {
        Seller seller = sellerRepository.findById(order.getSeller().getSellerId())
                .orElseThrow(() -> new SellerException("No Seller found for id: " + order.getSeller().getSellerId()));

        Transaction transaction = new Transaction();
        transaction.setSeller(seller);
        transaction.setOrder(order);
        transaction.setCustomer(order.getUser());

        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionBySellerId(Seller seller) {
        return transactionRepository.findBySeller_SellerId(seller.getSellerId());
    }

    @Override
    public List<Transaction> getAllTransaction() {
        return transactionRepository.findAll();
    }
}
