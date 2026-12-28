
package com.shuvora.config;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class AppConfig {

 // =====================================================
 // 1. SECURITY FILTER CHAIN
 // =====================================================

 @Bean
 public SecurityFilterChain securityFilterChain(HttpSecurity http)
         throws Exception {

  http
          // Disable CSRF for stateless JWT authentication
          .csrf(csrf -> csrf.disable())

          // Enable CORS
          .cors(cors ->
                  cors.configurationSource(corsConfigurationSource())
          )

          // Stateless session management
          .sessionManagement(session ->
                  session.sessionCreationPolicy(
                          SessionCreationPolicy.STATELESS
                  )
          )

          // Authorization rules
          .authorizeHttpRequests(auth -> auth

                  // Allow CORS preflight requests
                  .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                  // ---------------------------------------------
                  // PUBLIC AUTHENTICATION ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers("/auth/**").permitAll()

                  // ---------------------------------------------
                  // PUBLIC SELLER REGISTRATION AND LOGIN
                  // ---------------------------------------------

                  .requestMatchers(
                          HttpMethod.POST,
                          "/sellers"
                  ).permitAll()

                  .requestMatchers(
                          HttpMethod.POST,
                          "/sellers/login"
                  ).permitAll()

                  .requestMatchers(
                          HttpMethod.PATCH,
                          "/sellers/verify"
                  ).permitAll()

                  // ---------------------------------------------
                  // PUBLIC PRODUCT GET ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers(
                          HttpMethod.GET,
                          "/products",
                          "/products/**"
                  ).permitAll()

                  // Product creation requires seller/admin
                  .requestMatchers(
                          HttpMethod.POST,
                          "/products",
                          "/products/**"
                  ).hasAnyRole("SELLER", "ADMIN")

                  // Product updates require seller/admin
                  .requestMatchers(
                          HttpMethod.PUT,
                          "/products/**"
                  ).hasAnyRole("SELLER", "ADMIN")

                  .requestMatchers(
                          HttpMethod.PATCH,
                          "/products/**"
                  ).hasAnyRole("SELLER", "ADMIN")

                  // Product deletion requires seller/admin
                  .requestMatchers(
                          HttpMethod.DELETE,
                          "/products/**"
                  ).hasAnyRole("SELLER", "ADMIN")

                  // ---------------------------------------------
                  // PUBLIC REVIEW ENDPOINT
                  // ---------------------------------------------

                  .requestMatchers(
                          HttpMethod.GET,
                          "/api/reviews/product/**"
                  ).permitAll()

                  // ---------------------------------------------
                  // PUBLIC HOME PAGE ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers(
                          HttpMethod.GET,
                          "/home",
                          "/home/**"
                  ).permitAll()

                  // ---------------------------------------------
                  // ACTUATOR HEALTH ENDPOINT
                  // ---------------------------------------------

                  .requestMatchers(
                          "/actuator/health",
                          "/actuator/health/**"
                  ).permitAll()

                  // ---------------------------------------------
                  // ADMIN ONLY ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers("/admin/**")
                  .hasRole("ADMIN")

                  .requestMatchers("/api/coupons/admin/**")
                  .hasRole("ADMIN")

                  .requestMatchers(
                          "/api/transactions/**",
                          "/transactions/**"
                  ).hasRole("ADMIN")

                  // ---------------------------------------------
                  // SELLER AND ADMIN ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers(
                          "/sellers/**",
                          "/api/sellers/**"
                  ).hasAnyRole("SELLER", "ADMIN")

                  // ---------------------------------------------
                  // ALL OTHER API ENDPOINTS
                  // ---------------------------------------------

                  .requestMatchers("/api/**").authenticated()

                  // Other private endpoints
                  .requestMatchers(
                          "/users/**",
                          "/orders/**",
                          "/cart/**",
                          "/wishList/**",
                          "/wishlist/**"
                  ).authenticated()

                  // Deny all unspecified endpoints
                  .anyRequest().denyAll()
          )

          // Register custom JWT validation filter
          .addFilterBefore(
                  new JwtTokenValidator(),
                  BasicAuthenticationFilter.class
          );

  return http.build();
 }


 // =====================================================
 // 2. CORS CONFIGURATION
 // =====================================================

 @Bean
 public CorsConfigurationSource corsConfigurationSource() {

  return new CorsConfigurationSource() {

   @Override
   public CorsConfiguration getCorsConfiguration(
           HttpServletRequest request) {

    CorsConfiguration config = new CorsConfiguration();

    // Allowed frontend origins
    config.setAllowedOrigins(Arrays.asList(
            "http://localhost:3000",
            "http://localhost:5173"
    ));

    // Allowed HTTP methods
    config.setAllowedMethods(Arrays.asList(
            "GET",
            "POST",
            "PUT",
            "PATCH",
            "DELETE",
            "OPTIONS"
    ));

    // Allowed request headers
    config.setAllowedHeaders(Arrays.asList(
            "Authorization",
            "Content-Type",
            "Accept",
            "Origin"
    ));

    // Allow credentials
    config.setAllowCredentials(true);

    // Expose Authorization header
    config.setExposedHeaders(
            List.of("Authorization")
    );

    // Cache preflight response for one hour
    config.setMaxAge(3600L);

    return config;
   }
  };
 }


 // =====================================================
 // 3. PASSWORD ENCODER
 // =====================================================

 @Bean
 public PasswordEncoder passwordEncoder() {

  return new BCryptPasswordEncoder();
 }
}
