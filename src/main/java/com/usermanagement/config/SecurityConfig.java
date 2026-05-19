package com.usermanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Security configuration class for the application.
 *
 * This class provides beans for password encoding using BCrypt.
 * BCrypt is a secure hashing algorithm that is specifically designed
 * for password encoding with built-in salt generation.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Configuration
public class SecurityConfig {

    /**
     * Creates a BCryptPasswordEncoder bean.
     *
     * BCrypt Configuration:
     * - Strength: 12 (default, balances between security and performance)
     * - Automatically generates a salt for each password
     * - Produces a 60-character hash
     * - Implements the bcrypt algorithm which is designed to be slow
     *   to make brute-force attacks impractical
     *
     * The strength parameter determines the number of iterations:
     * - 10: ~10 ms per hash (minimum)
     * - 12: ~100 ms per hash (recommended)
     * - 15: ~1 second per hash (very secure but slower)
     *
     * @return PasswordEncoder bean configured with BCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

}
