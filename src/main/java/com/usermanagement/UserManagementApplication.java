package com.usermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for User Management System.
 *
 * This is the entry point for the Spring Boot application.
 * It enables auto-configuration and component scanning for the entire package.
 *
 * @author User Management Team
 * @version 1.0.0
 */
@SpringBootApplication
public class UserManagementApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        SpringApplication.run(UserManagementApplication.class, args);
    }

}
