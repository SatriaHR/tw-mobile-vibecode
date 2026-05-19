package com.usermanagement.service;

import com.usermanagement.dto.AuthResponse;
import com.usermanagement.dto.RegisterRequest;
import com.usermanagement.dto.LoginRequest;
import com.usermanagement.entity.User;
import com.usermanagement.exception.InvalidCredentialsException;
import com.usermanagement.exception.InvalidPasswordException;
import com.usermanagement.exception.UserAlreadyExistsException;
import com.usermanagement.exception.UserNotFoundException;
import com.usermanagement.repository.UserRepository;
import com.usermanagement.util.PasswordValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service class for user-related business logic.
 *
 * This service handles all user operations including registration, login,
 * password validation, and user lookup. It acts as the intermediary
 * between the controller and repository layers.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordValidator passwordValidator;
    private final PasswordEncoder passwordEncoder;

    /**
     * Constructor for dependency injection.
     *
     * @param userRepository The user repository for database operations
     * @param passwordValidator The password validator utility
     * @param passwordEncoder The password encoder for BCrypt encryption
     */
    public UserService(UserRepository userRepository,
                      PasswordValidator passwordValidator,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordValidator = passwordValidator;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new user with email and password.
     *
     * Process:
     * 1. Validates that passwords match
     * 2. Validates password against security requirements
     * 3. Checks if email already exists
     * 4. Encrypts password using BCrypt
     * 5. Saves user to database
     *
     * @param request The registration request containing email and password
     * @return AuthResponse with success status and user details
     * @throws InvalidPasswordException if password doesn't meet requirements
     * @throws UserAlreadyExistsException if email already registered
     */
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        log.info("Attempting to register user with email: {}", request.getEmail());

        try {
            // Validate that passwords match
            passwordValidator.validatePasswordsMatch(
                    request.getPassword(),
                    request.getConfirmPassword());

            // Validate password against security requirements
            passwordValidator.validatePassword(request.getPassword());

            // Check if user already exists
            if (userRepository.existsByEmail(request.getEmail())) {
                log.warn("Registration failed: Email already exists - {}", request.getEmail());
                throw new UserAlreadyExistsException(
                        "Email is already registered. Please use a different email or login.");
            }

            // Encrypt password using BCrypt
            String encryptedPassword = passwordEncoder.encode(request.getPassword());

            // Create and save new user
            User user = User.builder()
                    .email(request.getEmail())
                    .password(encryptedPassword)
                    .isActive(true)
                    .build();

            User savedUser = userRepository.save(user);

            log.info("User registered successfully with ID: {}", savedUser.getId());

            return AuthResponse.builder()
                    .status(HttpStatus.CREATED.value())
                    .message("User registered successfully")
                    .userId(savedUser.getId())
                    .email(savedUser.getEmail())
                    .success(true)
                    .build();

        } catch (UserAlreadyExistsException | InvalidPasswordException ex) {
            log.error("Registration failed: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error during registration", ex);
            throw new RuntimeException("An error occurred during registration", ex);
        }
    }

    /**
     * Authenticates a user with email and password.
     *
     * Process:
     * 1. Finds user by email
     * 2. Verifies password matches encrypted password using BCrypt
     * 3. Returns user details on successful authentication
     *
     * @param request The login request containing email and password
     * @return AuthResponse with success status and user details
     * @throws UserNotFoundException if email not found
     * @throws InvalidCredentialsException if password is incorrect
     */
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        log.info("Attempting to login user with email: {}", request.getEmail());

        try {
            // Find user by email
            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> {
                        log.warn("Login failed: User not found - {}", request.getEmail());
                        return new UserNotFoundException(
                                "Email not found. Please register or check your email address.");
                    });

            // Check if account is active
            if (!user.getIsActive()) {
                log.warn("Login failed: Account is inactive - {}", request.getEmail());
                throw new InvalidCredentialsException("Account is inactive. Please contact support.");
            }

            // Verify password using BCrypt
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                log.warn("Login failed: Invalid password for email - {}", request.getEmail());
                throw new InvalidCredentialsException("Invalid email or password. Please try again.");
            }

            log.info("User logged in successfully with ID: {}", user.getId());

            return AuthResponse.builder()
                    .status(HttpStatus.OK.value())
                    .message("Login successful")
                    .userId(user.getId())
                    .email(user.getEmail())
                    .success(true)
                    .build();

        } catch (UserNotFoundException | InvalidCredentialsException ex) {
            log.error("Login failed: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error during login", ex);
            throw new RuntimeException("An error occurred during login", ex);
        }
    }

    /**
     * Retrieves user information by user ID.
     *
     * @param userId The ID of the user to retrieve
     * @return The User entity
     * @throws UserNotFoundException if user not found
     */
    @Transactional(readOnly = true)
    public User getUserById(Long userId) {
        log.debug("Fetching user with ID: {}", userId);

        return userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found with ID: {}", userId);
                    return new UserNotFoundException("User not found with ID: " + userId);
                });
    }

    /**
     * Retrieves user information by email address.
     *
     * @param email The email of the user to retrieve
     * @return The User entity
     * @throws UserNotFoundException if user not found
     */
    @Transactional(readOnly = true)
    public User getUserByEmail(String email) {
        log.debug("Fetching user with email: {}", email);

        return userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("User not found with email: {}", email);
                    return new UserNotFoundException("User not found with email: " + email);
                });
    }

}
