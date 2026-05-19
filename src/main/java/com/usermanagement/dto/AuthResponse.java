package com.usermanagement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for authentication response.
 *
 * This class represents the response sent back to the client after
 * successful registration or login operations.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthResponse {

    /**
     * HTTP status code of the response.
     * Example: 200 for success, 400 for bad request.
     */
    private Integer status;

    /**
     * Descriptive message about the operation.
     * Example: "User registered successfully"
     */
    private String message;

    /**
     * User's unique identifier.
     * Returned on successful registration/login.
     */
    private Long userId;

    /**
     * User's email address.
     * Returned on successful registration/login.
     */
    private String email;

    /**
     * Success flag.
     * true if operation was successful, false otherwise.
     */
    private Boolean success;

}
