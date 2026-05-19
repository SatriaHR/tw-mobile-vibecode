package com.usermanagement.exception;

/**
 * Exception thrown when attempting to register a user with an email that already exists.
 *
 * This is a checked exception that indicates a business logic violation.
 * It should be handled at the controller level and return a 400 Bad Request.
 *
 * @author User Management Team
 * @version 1.0.0
 */
public class UserAlreadyExistsException extends RuntimeException {

    /**
     * Default constructor with error message.
     *
     * @param message The error message describing why the user already exists
     */
    public UserAlreadyExistsException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     *
     * @param message The error message
     * @param cause The root cause of the exception
     */
    public UserAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

}
