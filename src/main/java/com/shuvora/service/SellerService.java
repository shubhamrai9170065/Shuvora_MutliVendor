package com.shuvora.service;

import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.Seller;
import com.shuvora.exceptions.SellerException;
import com.shuvora.request.CreateSellerRequest;
import com.shuvora.request.UpdateSellerRequest;

import java.util.List;

public interface SellerService {
    Seller getSellerProfile(String jwtToken) throws SellerException;

    Seller createSeller(CreateSellerRequest request) throws Exception;

    Seller getSellerById(Long id) throws SellerException;

    Seller getSellerByEmail(String email) throws SellerException;

    List<Seller> getAllSellers(AccountStatus accountStatus);

    Seller updateSeller(Long id, UpdateSellerRequest request) throws Exception;

    void deleteSeller(Long id) throws SellerException;

    Seller verifyEmail(String email, String otp) throws Exception;
//    Seller verifyPhone(String phone, String otp) throws Exception;
    Seller updateSellerAccountStatus(Long id,AccountStatus accountStatus) throws Exception;
}
