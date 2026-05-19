package com.usermanagement.exception;

import com.usermanagement.dto.AuthResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler for the entire application.
 *
 * This class handles all exceptions thrown across the application
 * and provides consistent error responses to the client.
 * Uses @RestControllerAdvice for centralized exception handling.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * Handles UserAlreadyExistsException.
     * Returns 400 Bad Request status.
     *
     * @param ex The UserAlreadyExistsException
     * @param request The web request
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<AuthResponse> handleUserAlreadyExists(
            UserAlreadyExistsException ex,
            WebRequest request) {
        
        log.warn("User already exists exception: {}", ex.getMessage());
        
        AuthResponse response = AuthResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .success(false)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles UserNotFoundException.
     * Returns 404 Not Found status.
     *
     * @param ex The UserNotFoundException
     * @param request The web request
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<AuthResponse> handleUserNotFound(
            UserNotFoundException ex,
            WebRequest request) {
        
        log.warn("User not found exception: {}", ex.getMessage());
        
        AuthResponse response = AuthResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .success(false)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles InvalidCredentialsException.
     * Returns 401 Unauthorized status.
     *
     * @param ex The InvalidCredentialsException
     * @param request The web request
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<AuthResponse> handleInvalidCredentials(
            InvalidCredentialsException ex,
            WebRequest request) {
        
        log.warn("Invalid credentials exception: {}", ex.getMessage());
        
        AuthResponse response = AuthResponse.builder()
                .status(HttpStatus.UNAUTHORIZED.value())
                .message(ex.getMessage())
                .success(false)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    /**
     * Handles InvalidPasswordException.
     * Returns 400 Bad Request status.
     *
     * @param ex The InvalidPasswordException
     * @param request The web request
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<AuthResponse> handleInvalidPassword(
            InvalidPasswordException ex,
            WebRequest request) {
        
        log.warn("Invalid password exception: {}", ex.getMessage());
        
        AuthResponse response = AuthResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .success(false)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles validation errors from @Valid annotation.
     * Returns 400 Bad Request status with field-specific error messages.
     *
     * @param ex The MethodArgumentNotValidException
     * @param request The web request
     * @return ResponseEntity with validation error details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(
            MethodArgumentNotValidException ex,
            WebRequest request) {
        
        log.warn("Validation exception occurred");
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("message", "Validation failed");
        response.put("errors", errors);
        response.put("success", false);
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles all other exceptions.
     * Returns 500 Internal Server Error status.
     * This is a catch-all handler for unexpected exceptions.
     *
     * @param ex The Exception
     * @param request The web request
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<AuthResponse> handleGlobalException(
            Exception ex,
            WebRequest request) {
        
        log.error("An unexpected exception occurred", ex);
        
        AuthResponse response = AuthResponse.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("An unexpected error occurred. Please try again later.")
                .success(false)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
