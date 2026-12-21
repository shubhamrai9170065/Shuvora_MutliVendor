
package com.shuvora.service.impl;

import com.shuvora.config.JwtProvider;
import com.shuvora.domain.AccountStatus;
import com.shuvora.domain.User_Roles;
import com.shuvora.entity.Address;
import com.shuvora.entity.Seller;
import com.shuvora.entity.VerificationCode;
import com.shuvora.exceptions.SellerException;
import com.shuvora.repository.AddressRepository;
import com.shuvora.repository.SellerRepository;
import com.shuvora.repository.VerificationCodeRepository;
import com.shuvora.request.CreateSellerRequest;
import com.shuvora.request.UpdateSellerRequest;
import com.shuvora.service.AuthService;
import com.shuvora.service.SellerService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final AddressRepository addressRepository;
    private final VerificationCodeRepository verificationCodeRepository;

    // 1. Get seller profile using JWT
    @Override
    @Transactional(readOnly = true)
    public Seller getSellerProfile(String jwtToken) throws SellerException {

        String email = jwtProvider.getEmailFromToken(jwtToken);

        return getSellerByEmail(email);
    }

    // 2. Create seller
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Seller createSeller(CreateSellerRequest request) throws SellerException,Exception {

        VerificationCode verificationCode = verificationCodeRepository.findByEmail(request.getEmail());
        if (verificationCode == null ||
                request.getOtp() == null ||
                !passwordEncoder.matches(
                        request.getOtp(),
                        verificationCode.getOtp()
                )) {

            throw new Exception("Invalid or expired OTP");
        }
        // Check duplicate email
        Seller sellerExist = sellerRepository.findByEmail(request.getEmail());

        if (sellerExist != null) {
            throw new Exception("Email already registered.");
        }
        // Validate pickup address
        if (request.getPickupAddress() == null) {
            throw new Exception("Pickup address is required.");
        }

        if (request.getPickupAddress().getAddress() == null ||
                request.getPickupAddress().getAddress().isBlank()) {
            throw new Exception("Address field is required.");
        }

        if (request.getPickupAddress().getLandmark() == null ||
                request.getPickupAddress().getLandmark().isBlank()) {
            throw new Exception("Landmark is required.");
        }

        // Save pickup address
        Address address = addressRepository.save(request.getPickupAddress());

        // Create seller
        Seller seller = new Seller();

        seller.setSellerName(request.getSellerName());
        seller.setEmail(request.getEmail());
        seller.setMobile(request.getMobile());
        seller.setPassword(passwordEncoder.encode(request.getPassword()));

        // Set seller details
        seller.setPickupAddress(address);
        if(request.getBankDetails()!= null && request.getBankDetails().getAccountHolderName() != null && request.getBankDetails().getAccountNumber() != null && request.getBankDetails().getIfscCode()!=null) {
            seller.getBankDetails().setAccountHolderName(request.getBankDetails().getAccountHolderName());
            seller.getBankDetails().setAccountNumber(request.getBankDetails().getAccountNumber());
            seller.getBankDetails().setIfscCode(request.getBankDetails().getIfscCode());
        }

        if(request.getBusinessDetails() != null && request.getBusinessDetails().getBusinessName()!= null &&
                request.getBusinessDetails().getBusinessEmail() != null && request.getBusinessDetails().getBusinessAddress() != null &&
                request.getBusinessDetails().getBusinessMobile() != null && request.getBusinessDetails().getLogo() != null){
            seller.getBusinessDetails().setBusinessName(request.getBusinessDetails().getBusinessName());
            seller.getBusinessDetails().setBusinessEmail(request.getBusinessDetails().getBusinessEmail());
            seller.getBusinessDetails().setBusinessAddress(request.getBusinessDetails().getBusinessAddress());
            seller.getBusinessDetails().setBusinessMobile(request.getBusinessDetails().getBusinessMobile());
            seller.getBusinessDetails().setLogo(request.getBusinessDetails().getLogo());
            seller.getBusinessDetails().setBanner(request.getBusinessDetails().getBanner());
        }

        seller.setGSTIN(request.getGSTIN());

        // Set role
        seller.setRole(User_Roles.ROLE_SELLER);

        // Initial account status
        seller.setAccountStatus(AccountStatus.PENDING_VERIFICATION);

        // Email initially unverified
        seller.setEmailVerified(false);
        seller.setVerificationCode(verificationCode);
        verificationCode.setSeller(seller);
        verificationCodeRepository.save(verificationCode);
        return sellerRepository.save(seller);
    }

    // 3. Get seller by ID
    @Override
    @Transactional(readOnly = true)
    public Seller getSellerById(Long id) throws SellerException {

        return sellerRepository.findById(id)
                .orElseThrow(() ->
                        new SellerException("Seller not found with id: " + id));
    }

    // 4. Get seller by email
    @Override
    @Transactional(readOnly = true)
    public Seller getSellerByEmail(String email) throws SellerException {

        Seller seller = sellerRepository.findByEmail(email);

        if (seller == null) {
            throw new SellerException("No seller exists for email: " + email);
        }

        return seller;
    }

    // 5. Get all sellers by account status
    @Override
    @Transactional(readOnly = true)
    public List<Seller> getAllSellers(AccountStatus accountStatus) {

        return sellerRepository.findByAccountStatus(accountStatus);
    }

    // 6. Update seller
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Seller updateSeller(Long id, UpdateSellerRequest request)
            throws Exception {

        Seller existingSeller = getSellerById(id);

        // Update seller name
        if (request.getSellerName() != null) {

            if (request.getSellerName().isBlank()) {
                throw new Exception("Seller name cannot be blank.");
            }

            existingSeller.setSellerName(request.getSellerName());
        }

        // Update email with duplicate check
        if (request.getEmail() != null &&
                !request.getEmail().equals(existingSeller.getEmail())) {

            if (request.getEmail().isBlank()) {
                throw new Exception("Email cannot be blank.");
            }

            Seller sellerWithEmail =
                    sellerRepository.findByEmail(request.getEmail());

            if (sellerWithEmail != null) {
                throw new Exception("Email already registered.");
            }

            existingSeller.setEmail(request.getEmail());

            // New email must be verified again
            existingSeller.setEmailVerified(false);
        }

        // Update mobile
        if (request.getMobile() != null) {
            existingSeller.setMobile(request.getMobile());
        }

        // Update business details
        if (request.getBusinessDetails() != null) {

            if (existingSeller.getBusinessDetails() == null) {

                existingSeller.setBusinessDetails(
                        request.getBusinessDetails()
                );

            } else if (request.getBusinessDetails().getBusinessName() != null) {

                existingSeller.getBusinessDetails().setBusinessName(
                        request.getBusinessDetails().getBusinessName()
                );
            }
        }

        // Update bank details
        if (request.getBankDetails() != null) {

            if (existingSeller.getBankDetails() == null) {

                existingSeller.setBankDetails(
                        request.getBankDetails()
                );

            } else {

                if (request.getBankDetails().getAccountNumber() != null) {

                    existingSeller.getBankDetails().setAccountNumber(
                            request.getBankDetails().getAccountNumber()
                    );
                }

                if (request.getBankDetails().getAccountHolderName() != null) {

                    existingSeller.getBankDetails().setAccountHolderName(
                            request.getBankDetails().getAccountHolderName()
                    );
                }

                if (request.getBankDetails().getIfscCode() != null) {

                    existingSeller.getBankDetails().setIfscCode(
                            request.getBankDetails().getIfscCode()
                    );
                }
            }
        }

        // Update pickup address
        if (request.getPickupAddress() != null) {

            Address existingAddress = existingSeller.getPickupAddress();

            if (existingAddress == null) {

                existingAddress = new Address();
                existingSeller.setPickupAddress(existingAddress);
            }

            if (request.getPickupAddress().getAddress() != null) {

                existingAddress.setAddress(
                        request.getPickupAddress().getAddress()
                );
            }

            if (request.getPickupAddress().getLandmark() != null) {

                existingAddress.setLandmark(
                        request.getPickupAddress().getLandmark()
                );
            }

            if (request.getPickupAddress().getState() != null) {

                existingAddress.setState(
                        request.getPickupAddress().getState()
                );
            }

            if (request.getPickupAddress().getCity() != null) {

                existingAddress.setCity(
                        request.getPickupAddress().getCity()
                );
            }

            if (request.getPickupAddress().getMobileNumber() != null) {

                existingAddress.setMobileNumber(
                        request.getPickupAddress().getMobileNumber()
                );
            }

            addressRepository.save(existingAddress);
        }

        return sellerRepository.save(existingSeller);
    }

    // 7. Delete seller
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSeller(Long id) throws SellerException {

        Seller seller = getSellerById(id);

        sellerRepository.delete(seller);
    }

    // 8. Verify seller email
    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Seller verifyEmail(String email, String otp) throws SellerException,Exception {

        Seller seller = getSellerByEmail(email);

        if (seller.isEmailVerified()) {
            throw new Exception("Email is already verified.");
        }

        if (otp == null || otp.isBlank()) {
            throw new Exception("OTP is required.");
        }

        seller.setEmailVerified(true);
        return sellerRepository.save(seller);
    }

    // 9. Update seller account status
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Seller updateSellerAccountStatus(
            Long id,
            AccountStatus accountStatus
    ) throws Exception {

        Seller seller = getSellerById(id);

        if (accountStatus == null) {
            throw new Exception("Account status is required.");
        }

        seller.setAccountStatus(accountStatus);

        return sellerRepository.save(seller);
    }
}
