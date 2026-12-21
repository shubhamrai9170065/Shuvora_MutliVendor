
package com.shuvora.service.impl;

import com.shuvora.domain.AccountStatus;
import com.shuvora.entity.Seller;
import com.shuvora.entity.User;
import com.shuvora.repository.SellerRepository;
import com.shuvora.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CustomUserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;

    // Prefix used to identify seller authentication.
    public static final String SELLER_PREFIX = "seller_";

    // Prefix used to identify customer authentication.
    public static final String SIGNING_PREFIX = "signing_";

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // Step 1: Validate username.
        if (username == null || username.isBlank()) {
            throw new UsernameNotFoundException(
                    "Email cannot be empty"
            );
        }

        // Step 2: Normalize email.
        username = username.trim().toLowerCase(Locale.ROOT);

        // =====================================================
        // SELLER AUTHENTICATION
        // =====================================================

        // Check whether username starts with seller_.
        if (username.startsWith(SELLER_PREFIX)) {

            // Remove seller_ prefix.
            // seller_ankur@gmail.com becomes ankur@gmail.com.
            String email = username.substring(
                    SELLER_PREFIX.length()
            );

            // Find seller using original email.
            Seller seller = sellerRepository.findByEmail(email);

            // Check whether seller exists.
            if (seller == null) {
                throw new UsernameNotFoundException(
                        "Seller not found with email: " + email
                );
            }

            // Only ACTIVE sellers can log in.
//            if (seller.getAccountStatus() != AccountStatus.ACTIVE) {
//                throw new UsernameNotFoundException(
//                        "Seller account is not active"
//                );
//            }

            // Return seller authentication details.
            //
            // IMPORTANT:
            // Keep seller_ prefix in the principal username.
            // This allows JWT authentication to identify sellers.
            return new org.springframework.security.core.userdetails.User(
                    seller.getEmail(),
                    seller.getPassword(),
                    List.of(
                            new SimpleGrantedAuthority(
                                    seller.getRole().name()
                            )
                    )
            );
//            return new org.springframework.security.core.userdetails.User(
//                    SELLER_PREFIX + seller.getEmail(),     // if we write this then in authseriveimpl.emailLogin.autheticate we have to use extra if else to remove this prefix seler
//                    seller.getPassword(),
//                    List.of(
//                            new SimpleGrantedAuthority(
//                                    seller.getRole().name()
//                            )
//                    )
//            );
        }

        // =====================================================
        // CUSTOMER AUTHENTICATION
        // =====================================================

        // Remove signing_ prefix if present.
        if (username.startsWith(SIGNING_PREFIX)) {

            username = username.substring(
                    SIGNING_PREFIX.length()
            );
        }

        // Find customer using original email.
        User user = userRepository.findByEmail(username);

        // Check whether customer exists.
        if (user == null) {
            throw new UsernameNotFoundException(
                    "Customer not found with email: " + username
            );
        }

        // Return customer authentication details.
        //
        // Customer username remains the original email.
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(
                        new SimpleGrantedAuthority(
                                user.getRole().name()
                        )
                )
        );
    }
}
