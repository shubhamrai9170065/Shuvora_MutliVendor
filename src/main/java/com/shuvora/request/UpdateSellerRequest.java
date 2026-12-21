package com.shuvora.request;

import com.shuvora.entity.Address;
import com.shuvora.entity.BankDetails;
import com.shuvora.entity.BusinessDetails;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UpdateSellerRequest {

    private String sellerName;
    private String mobile;
    private String email;
    private String password;
    private BusinessDetails businessDetails = new BusinessDetails();
    private BankDetails bankDetails = new BankDetails();
    private Address pickupAddress = new Address();
    private String GSTIN;

}
