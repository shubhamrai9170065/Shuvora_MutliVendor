package com.shuvora.service.impl;

import com.shuvora.config.JwtProvider;
import com.shuvora.domain.User_Roles;
import com.shuvora.entity.*;
import com.shuvora.repository.*;
import com.shuvora.request.EmailLoginRequest;
import com.shuvora.request.PasswordLoginRequest;
import com.shuvora.request.SignUpRequest;
import com.shuvora.response.AuthResponse;
import com.shuvora.service.AuthService;
import com.shuvora.utils.OtpUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;
    private final WishListRepository wishListRepository;
    private final JwtProvider jwtProvider;
    private final VerificationCodeRepository verificationCodeRepository;
    private final EmailService mailService;
    private final CustomUserService customUserService;
    private final SellerRepository sellerRepository;
//    private static final String SIGNING_PREFIX = "signing_";
//    private static final String SELLER_PREFIX = "seller_";


    @Override
    public String creatUser(SignUpRequest request) {

        // 1. Validate request
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        String email = request.getEmail().trim().toLowerCase();

        // 2. Find and validate OTP
        // 2. Find and validate OTP
        VerificationCode verificationCode =
                verificationCodeRepository.findByEmail(email);

        if (verificationCode == null ||
                request.getOtp() == null ||
                request.getOtp().isBlank() ||
                !passwordEncoder.matches(
                        request.getOtp().trim(),
                        verificationCode.getOtp()
                )) {

            throw new RuntimeException("Invalid or expired OTP");
        }
        // 3. Check whether user already exists
        User user = userRepository.findByEmail(email);

        if (user == null) {

            // 4. Create new User
            User newUser = new User();

            newUser.setEmail(email);
            newUser.setFirstName(request.getFirstName());
            newUser.setLastName(request.getLastName());
            newUser.setMobileNumber(request.getMobileNum());
            newUser.setPassword(
                    passwordEncoder.encode(request.getPassword())
            );
            newUser.setRole(User_Roles.ROLE_CUSTOMER);
            newUser.setVerificationCode(verificationCode);

            // 5. Save User
            user = userRepository.save(newUser);

            verificationCode.setUser(user);
            // 6. Create Cart
            Cart cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);

            // 7. Create WishList
//            WishList wishList = new WishList();
//            wishList.setUser(user);
//            wishListRepository.save(wishList);
        }

        // 8. Map VerificationCode with User
        verificationCode.setUser(user);
        verificationCode.setSeller(null);

        user.setVerificationCode(verificationCode);

        verificationCodeRepository.save(verificationCode);

        // 9. Create Authentication
        List<GrantedAuthority> authorities = new ArrayList<>();

        authorities.add(
                new SimpleGrantedAuthority(
                        user.getRole().toString()
                )
        );

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        request.getPassword(),
                        authorities
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        // 10. Generate JWT
        return jwtProvider.generateToken(authentication);
    }



    @Override
    public String sendLoginAndSingUpOTP(
            String email, User_Roles role) throws Exception {

        String SIGNING_PREFIX = "signing_";

        boolean isLogin = email.startsWith(SIGNING_PREFIX);

        if (isLogin) {
            email = email.substring(SIGNING_PREFIX.length());
        }

        VerificationCode verificationCode =
                verificationCodeRepository.findByEmail(email);

        if (verificationCode != null) {
            verificationCodeRepository.delete(verificationCode);
        }

        verificationCode = new VerificationCode();

        if (isLogin) {

            if (role == User_Roles.ROLE_SELLER) {

                Seller seller = sellerRepository.findByEmail(email);

                if (seller == null) {
                    throw new Exception("Seller does not exist");
                }

                verificationCode.setSeller(seller);

            } else {

                User user = userRepository.findByEmail(email);

                if (user == null) {
                    throw new Exception("User does not exist");
                }

                verificationCode.setUser(user);
            }
        }

        String otp = OtpUtils.generateOtp();

        verificationCode.setOtp(passwordEncoder.encode(otp));
        verificationCode.setEmail(email);

        verificationCodeRepository.save(verificationCode);

        String subject = "Shuvora – Your Login Verification Code";
        String text = "Hello,\n" +
                "\n" +
                "Welcome to **Shuvora!**\n" +
                "\n" +
                "Thank you for creating an account with us. To complete your registration, please use the following One-Time Password (OTP) to verify your email address.\n" +
                "\n" +
                "Your Verification OTP: " + otp + "\n" +
                "\n" +
                "This OTP is valid for 5 minutes. Please do not share it with anyone.\n" +
                "\n" +
                "If you did not initiate this registration, please ignore this email.\n" +
                "\n" +
                "Thank you for choosing Shuvora!\n" +
                "\n" +
                "Best Regards,  \n" +
                "Team Shuvora  \n" +
                "Your Shopping, Your Experience.";

        mailService.sendVerificationOTPMail(email, otp, subject, text);
        return "";
    }

    @Override
    public AuthResponse emailLogin(EmailLoginRequest request) throws Exception {
        String userName = request.getEmail();
        System.out.println(userName);
        String otp = request.getOtp();

        Authentication authentication = authenicate(userName, otp);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwtToken(token);
        authResponse.setMessage("Logged In Successfully");
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String roleName = authorities.isEmpty() ? null : authorities.iterator().next().getAuthority();
        authResponse.setRole(User_Roles.valueOf(roleName));
        return authResponse;
    }


    private Authentication authenicate(String userName, String otp) {

//        boolean isSeller = userName.startsWith(
//                CustomUserService.SELLER_PREFIX
//        );
//
//        // 4. Remove prefix only for VerificationCode lookup.
//        String email;
//
//        if (isSeller) {
//            email = userName.substring(
//                    CustomUserService.SELLER_PREFIX.length()
//            );
//        } else if (userName.startsWith(CustomUserService.SIGNING_PREFIX)) {
//            email = userName.substring(
//                    CustomUserService.SIGNING_PREFIX.length()
//            );
//        } else {
//            email = userName;
//        }

        UserDetails userDetails = customUserService.loadUserByUsername(userName);
        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username");
        }
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(userDetails.getUsername());
        if (verificationCode == null ||
                otp == null ||
                otp.isBlank() ||
                !passwordEncoder.matches(
                        otp.trim(),
                        verificationCode.getOtp()
                )) {

            throw new BadCredentialsException(
                    "Invalid username or password or otp"
            );
        }
        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities());
    }


    @Override
    public AuthResponse passwordLogin(PasswordLoginRequest request) throws Exception {

        // 1. Validate email and password
        if (request.getEmail() == null || request.getEmail().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {

            throw new IllegalArgumentException("Email and password are required");
        }

        // 2. Normalize email
        String email = request.getEmail().trim().toLowerCase();

        // 3. Load user details
        UserDetails userDetails = customUserService.loadUserByUsername(email);

        // 4. Verify password using BCrypt
        if (!passwordEncoder.matches(request.getPassword(), userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        // 5. Create authenticated object
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

        // 6. Set authentication in SecurityContext
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 7. Generate JWT token
        String jwt = jwtProvider.generateToken(authentication);

        // 8. Get user role
        Collection<? extends GrantedAuthority> authorities =
                authentication.getAuthorities();

        if (authorities.isEmpty()) {
            throw new BadCredentialsException("User role not found");
        }

        String roleName = authorities.iterator().next().getAuthority();

        // 9. Return authentication response
        AuthResponse auth = new AuthResponse();
        auth.setJwtToken(jwt);
        auth.setMessage("Logged In Successfully with  password");
        auth.setRole(User_Roles.valueOf(roleName));
        return auth;
    }
}