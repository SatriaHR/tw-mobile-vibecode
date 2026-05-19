package com.usermanagement.exception;

/**
 * Exception thrown when user provides invalid credentials during login.
 *
 * This is a checked exception that indicates invalid authentication attempt.
 * It should be handled at the controller level and return a 401 Unauthorized.
 *
 * @author User Management Team
 * @version 1.0.0
 */
public class InvalidCredentialsException extends RuntimeException {

    /**
     * Default constructor with error message.
     *
     * @param message The error message describing the invalid credentials
     */
    public InvalidCredentialsException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     *
     * @param message The error message
     * @param cause The root cause of the exception
     */
    public InvalidCredentialsException(String message, Throwable cause) {
        super(message, cause);
    }

}
