package com.usermanagement.controller;

import com.usermanagement.dto.AuthResponse;
import com.usermanagement.dto.LoginRequest;
import com.usermanagement.dto.RegisterRequest;
import com.usermanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for authentication endpoints.
 *
 * This controller handles user registration and login operations.
 * All requests are validated using Jakarta validation annotations.
 * Exceptions are handled globally by GlobalExceptionHandler.
 *
 * Base URL: /api/auth
 *
 * @author User Management Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    private final UserService userService;

    /**
     * Constructor for dependency injection.
     *
     * @param userService The user service for business logic
     */
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Register a new user.
     *
     * Endpoint: POST /api/auth/register
     *
     * Request body should contain:
     * - email: User's email address (must be valid email format)
     * - password: User's password (min 8 chars, must include uppercase, lowercase, number, special char)
     * - confirmPassword: Confirmation of password (must match password)
     *
     * Success Response (201 Created):
     * {
     *   "status": 201,
     *   "message": "User registered successfully",
     *   "userId": 1,
     *   "email": "user@example.com",
     *   "success": true
     * }
     *
     * Error Response (400 Bad Request):
     * {
     *   "status": 400,
     *   "message": "Error message describing the issue",
     *   "success": false
     * }
     *
     * @param request The registration request with email and password
     * @return ResponseEntity with registration result
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Received registration request for email: {}", request.getEmail());
        
        AuthResponse response = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Login an existing user.
     *
     * Endpoint: POST /api/auth/login
     *
     * Request body should contain:
     * - email: User's email address (must be valid email format)
     * - password: User's password
     *
     * Success Response (200 OK):
     * {
     *   "status": 200,
     *   "message": "Login successful",
     *   "userId": 1,
     *   "email": "user@example.com",
     *   "success": true
     * }
     *
     * Error Response (401 Unauthorized):
     * {
     *   "status": 401,
     *   "message": "Invalid email or password. Please try again.",
     *   "success": false
     * }
     *
     * Error Response (404 Not Found):
     * {
     *   "status": 404,
     *   "message": "Email not found. Please register or check your email address.",
     *   "success": false
     * }
     *
     * @param request The login request with email and password
     * @return ResponseEntity with login result
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("Received login request for email: {}", request.getEmail());
        
        AuthResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint to verify the service is running.
     *
     * Endpoint: GET /api/auth/health
     *
     * Response (200 OK):
     * {
     *   "status": "UP",
     *   "message": "User Management Service is running"
     * }
     *
     * @return ResponseEntity with health status
     */
    @GetMapping("/health")
    public ResponseEntity<?> health() {
        log.debug("Health check endpoint called");
        
        return ResponseEntity.ok()
                .body(java.util.Map.of(
                        "status", "UP",
                        "message", "User Management Service is running"
                ));
    }

}
