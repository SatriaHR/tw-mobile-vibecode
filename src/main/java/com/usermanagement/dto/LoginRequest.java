package com.usermanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for user login request.
 *
 * This class represents the data sent by a client to authenticate.
 * All fields are validated using Jakarta validation annotations.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    /**
     * User's email address.
     * Must be a valid email format.
     * Cannot be blank.
     */
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be blank")
    private String email;

    /**
     * User's password.
     * Cannot be blank.
     */
    @NotBlank(message = "Password cannot be blank")
    private String password;

}
