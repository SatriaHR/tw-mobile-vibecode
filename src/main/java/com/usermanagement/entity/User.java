package com.usermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * User Entity class representing a user in the system.
 *
 * This entity is mapped to the 'users' table in the database.
 * It contains user information including email, encrypted password, and metadata.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    /**
     * Unique identifier for the user.
     * Auto-generated primary key.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * User's email address.
     * Must be unique across all users.
     * Validated using @Email annotation.
     */
    @Column(nullable = false, unique = true)
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be blank")
    private String email;

    /**
     * User's encrypted password.
     * Should be encrypted using BCrypt algorithm.
     * Never stored in plain text.
     */
    @Column(nullable = false)
    @NotBlank(message = "Password cannot be blank")
    private String password;

    /**
     * Account creation timestamp.
     * Set automatically when the user is created.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Last account update timestamp.
     * Set automatically on each update.
     */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Flag indicating if the account is active.
     * Default value is true when account is created.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    /**
     * JPA lifecycle callback executed before persisting the entity.
     * Sets the creation and update timestamps.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * JPA lifecycle callback executed before updating the entity.
     * Updates the modified timestamp.
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
