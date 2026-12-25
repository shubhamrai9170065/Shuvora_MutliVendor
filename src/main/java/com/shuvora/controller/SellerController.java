package com.shuvora.controller;

import com.shuvora.config.JwtProvider;
import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.Seller;
import com.shuvora.entity.SellerReport;
import com.shuvora.entity.VerificationCode;
import com.shuvora.repository.VerificationCodeRepository;
import com.shuvora.request.CreateSellerRequest;
import com.shuvora.request.EmailLoginRequest;
import com.shuvora.request.EmailVerifyRequest;
import com.shuvora.request.UpdateSellerRequest;
import com.shuvora.response.AuthResponse;
import com.shuvora.service.AuthService;
import com.shuvora.service.SellerReportService;
import com.shuvora.service.SellerService;
import com.shuvora.service.impl.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;
    private final AuthService authService;
    private final VerificationCodeRepository verificationCodeRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final SellerReportService sellerReportService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginSeller(@RequestBody EmailLoginRequest request) throws Exception{
        String email = request.getEmail();

        request.setEmail("seller_" + email);
        System.out.println(request.getEmail());
        AuthResponse authResponse = authService.emailLogin(request);
        return ResponseEntity.ok(authResponse);
    }

    @PatchMapping("/verify")
    public ResponseEntity<Seller> verifySellerEmail(
            @RequestBody EmailVerifyRequest emailVerifyRequest) throws Exception {

        VerificationCode verificationCode =
                verificationCodeRepository.findByEmail(emailVerifyRequest.getEmail());

        if (verificationCode == null ||
                emailVerifyRequest.getOtp() == null ||
                !passwordEncoder.matches(emailVerifyRequest.getOtp(), verificationCode.getOtp())) {

            throw new Exception("Wrong OTP");
        }

        Seller seller = sellerService.verifyEmail(
                verificationCode.getEmail(), verificationCode.getOtp()
        );

        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Seller> createSeller(@RequestBody CreateSellerRequest request) throws Exception{

        Seller savedSeller = sellerService.createSeller(request);


        String subject = "Welcome to Shuvora – Verify Your Seller Registration";
        String verificationLink = "http://localhost:3000/verify-seller/";
        String text = "Hello " + request.getSellerName() + ",\n\n" +
                "Welcome to Shuvora – Your Shopping, Your Experience!\n\n" +
                "Thank you for your interest in becoming a seller on Shuvora. " +
                "We are excited to have your business join our growing marketplace.\n\n" +
                "To continue with your seller registration, please verify your email address " +
                "by clicking the verification link below:\n\n" +
                "Verify Your Seller Account:\n" +
                verificationLink + "\n\n" +
                "This verification link is valid for 15 minutes and can only be used once.\n\n" +
                "After verifying your email address, you can proceed with the seller onboarding " +
                "process and submit your business and bank details.\n\n" +
                "If you did not initiate this registration, please ignore this email.\n\n" +
                "Thank you for choosing Shuvora as your business partner.\n\n" +
                "Best Regards,\n" +
                "Shuvora Seller Support Team\n" +
                "Your Shopping, Your Experience.";

            emailService.sendVerificationOTPMail(request.getEmail(),request.getOtp(),subject,text);
            return new ResponseEntity<>(savedSeller,HttpStatus.CREATED);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable Long id) throws Exception{
        Seller seller = sellerService.getSellerById(id);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping("/profile")
    public ResponseEntity<Seller> getSellerProfile(@RequestHeader("Authorization")  String jwt) throws Exception{
        Seller seller = sellerService.getSellerProfile(jwt);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Seller> getSellerByEmail(@PathVariable String email) throws Exception{
        Seller seller = sellerService.getSellerByEmail(email);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Seller>> getAllSeller(@RequestParam(required = false) AccountStatus accountStatus) throws Exception{
        List<Seller> seller = sellerService.getAllSellers(accountStatus);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @PatchMapping
    public ResponseEntity<Seller> updateSeller(@RequestHeader("Authorization") String jwt,@RequestBody UpdateSellerRequest request) throws Exception{
        Seller seller = sellerService.getSellerProfile(jwt);
        Seller updatedSeller = sellerService.updateSeller(seller.getSellerId(), request);
        return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable Long id) throws Exception {
        sellerService.deleteSeller(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/report")
    public ResponseEntity<SellerReport> getSellerReport(@RequestHeader("Authorization") String jwt) throws Exception{
//        String email = jwtProvider.getEmailFromToken(jwt);
//        Seller seller =  sellerService.getSellerByEmail(email);
        Seller seller = sellerService.getSellerProfile(jwt);
        SellerReport report = sellerReportService.getSellerReport(seller);
        return new ResponseEntity<>(report, HttpStatus.OK);
    }
}
