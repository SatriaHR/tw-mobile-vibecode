package com.usermanagement.exception;

/**
 * Exception thrown when a user cannot be found in the system.
 *
 * This is a checked exception that indicates a resource not found condition.
 * It should be handled at the controller level and return a 404 Not Found.
 *
 * @author User Management Team
 * @version 1.0.0
 */
public class UserNotFoundException extends RuntimeException {

    /**
     * Default constructor with error message.
     *
     * @param message The error message describing why the user was not found
     */
    public UserNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     *
     * @param message The error message
     * @param cause The root cause of the exception
     */
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
