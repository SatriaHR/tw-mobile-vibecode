package com.usermanagement.util;

import com.usermanagement.exception.InvalidPasswordException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * Utility class for password validation.
 *
 * This component validates passwords against security requirements
 * including minimum length, uppercase letters, numbers, and special characters.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Component
@Slf4j
public class PasswordValidator {

    // Regular expressions for password validation
    private static final String UPPERCASE_REGEX = ".*[A-Z].*";
    private static final String LOWERCASE_REGEX = ".*[a-z].*";
    private static final String DIGIT_REGEX = ".*\\d.*";
    private static final String SPECIAL_CHAR_REGEX = ".*[!@#$%^&*()_+\\-=\\[\\]{};:'\",.<>?/\\\\|`~].*";

    // Password configuration constants
    private static final int MIN_PASSWORD_LENGTH = 8;

    /**
     * Validates a password against security requirements.
     *
     * Requirements:
     * - Minimum 8 characters
     * - At least one uppercase letter (A-Z)
     * - At least one lowercase letter (a-z)
     * - At least one digit (0-9)
     * - At least one special character
     *
     * @param password The password to validate
     * @throws InvalidPasswordException if the password does not meet requirements
     */
    public void validatePassword(String password) {
        log.debug("Validating password");

        if (password == null || password.isEmpty()) {
            log.warn("Password validation failed: password is null or empty");
            throw new InvalidPasswordException("Password cannot be null or empty");
        }

        if (password.length() < MIN_PASSWORD_LENGTH) {
            log.warn("Password validation failed: password too short");
            throw new InvalidPasswordException(
                    "Password must be at least " + MIN_PASSWORD_LENGTH + " characters long");
        }

        if (!Pattern.matches(UPPERCASE_REGEX, password)) {
            log.warn("Password validation failed: no uppercase letter");
            throw new InvalidPasswordException(
                    "Password must contain at least one uppercase letter");
        }

        if (!Pattern.matches(LOWERCASE_REGEX, password)) {
            log.warn("Password validation failed: no lowercase letter");
            throw new InvalidPasswordException(
                    "Password must contain at least one lowercase letter");
        }

        if (!Pattern.matches(DIGIT_REGEX, password)) {
            log.warn("Password validation failed: no digit");
            throw new InvalidPasswordException(
                    "Password must contain at least one digit");
        }

        if (!Pattern.matches(SPECIAL_CHAR_REGEX, password)) {
            log.warn("Password validation failed: no special character");
            throw new InvalidPasswordException(
                    "Password must contain at least one special character (!@#$%^&*()_+-=[]{};:'\",.<>?/\\|`~)");
        }

        log.debug("Password validation successful");
    }

    /**
     * Validates that two passwords match.
     *
     * @param password The original password
     * @param confirmPassword The confirmation password
     * @throws InvalidPasswordException if passwords do not match
     */
    public void validatePasswordsMatch(String password, String confirmPassword) {
        log.debug("Validating password match");

        if (!password.equals(confirmPassword)) {
            log.warn("Password validation failed: passwords do not match");
            throw new InvalidPasswordException("Passwords do not match");
        }

        log.debug("Passwords match successfully");
    }

}
