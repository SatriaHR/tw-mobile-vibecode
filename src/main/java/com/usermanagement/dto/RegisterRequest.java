package com.usermanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for user registration request.
 *
 * This class represents the data sent by a client to register a new user.
 * All fields are validated using Jakarta validation annotations.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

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
     * Minimum 8 characters.
     * Must contain at least one uppercase letter.
     * Must contain at least one number.
     * Must contain at least one special character.
     */
    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;

    /**
     * Confirmation password.
     * Must match the password field.
     */
    @NotBlank(message = "Confirm password cannot be blank")
    private String confirmPassword;

}
