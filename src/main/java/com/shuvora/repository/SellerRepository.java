package com.shuvora.repository;

import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository extends JpaRepository<Seller, Long> {
   Seller findByEmail(String email);
   List<Seller> findByAccountStatus(AccountStatus accountStatus);
   long countByAccountStatus(AccountStatus accountStatus);
//   Seller  findByMobile(String mobile);
}
