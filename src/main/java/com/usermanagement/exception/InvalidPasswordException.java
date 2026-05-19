package com.usermanagement.exception;

/**
 * Exception thrown when a password does not meet security requirements.
 *
 * This is a checked exception that indicates password validation failure.
 * It should be handled at the controller level and return a 400 Bad Request.
 *
 * @author User Management Team
 * @version 1.0.0
 */
public class InvalidPasswordException extends RuntimeException {

    /**
     * Default constructor with error message.
     *
     * @param message The error message describing why the password is invalid
     */
    public InvalidPasswordException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     *
     * @param message The error message
     * @param cause The root cause of the exception
     */
    public InvalidPasswordException(String message, Throwable cause) {
        super(message, cause);
    }

}
