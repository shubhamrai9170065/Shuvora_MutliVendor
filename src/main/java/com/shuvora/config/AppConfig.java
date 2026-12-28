
package com.shuvora.config;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
import java.util.Collections;

@Configuration
@EnableWebSecurity
public class AppConfig {

 // =========================================================
 // 1. SECURITY FILTER CHAIN
 // =========================================================

 @Bean
 SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

  http
          .csrf(csrf -> csrf.disable())

          .cors(cors -> cors.configurationSource(corsConfigurationSource()))

          .sessionManagement(session -> session
                  .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
          )

          .authorizeHttpRequests(authorize -> authorize

                  // Public authentication endpoints
                  .requestMatchers("/api/auth/**").permitAll()

                  // Public product reviews endpoint
                  .requestMatchers("/api/product/*/reviews").permitAll()

                  // All other API endpoints require authentication7
                  .requestMatchers("/api/**").authenticated()
                  .requestMatchers("/admin/**").hasRole("ADMIN")

                  // Allow all remaining requests
                  .anyRequest().permitAll()
          )

          // Add custom JWT validation filter
          .addFilterBefore(
                  new JwtTokenValidator(),
                  BasicAuthenticationFilter.class
          );

  return http.build();
 }


 // =========================================================
 // 2. CORS CONFIGURATION
 // =========================================================

 @Bean
 CorsConfigurationSource corsConfigurationSource() {

  return new CorsConfigurationSource() {

   @Override
   public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {

    CorsConfiguration cfg = new CorsConfiguration();

    // Allowed frontend origins
    cfg.setAllowedOrigins(Collections.singletonList("*"));

    // Allowed HTTP methods
    cfg.setAllowedMethods(Collections.singletonList("*"));

    // Allowed request headers
    cfg.setAllowedHeaders(Collections.singletonList("*"));

    // Allow credentials
    cfg.setAllowCredentials(true);

    // Expose Authorization header
    cfg.setExposedHeaders(
            Collections.singletonList("Authorization")
    );

    // Cache preflight response for one hour
    cfg.setMaxAge(3600L);

    return cfg;
   }
  };
 }


 // =========================================================
 // 3. PASSWORD ENCODER
 // =========================================================

 @Bean
 PasswordEncoder passwordEncoder() {

  return new BCryptPasswordEncoder();
 }

}
