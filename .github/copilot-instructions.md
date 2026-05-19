# User Management System - Development Instructions

## Project Overview

This is a Spring Boot user management system with secure registration and login APIs using BCrypt password encryption and H2 database for local storage.

## Key Principles

- Clean architecture with clear separation of concerns
- Comprehensive documentation and code comments
- Strong exception handling and validation
- Security-first approach to password handling
- Lightweight and efficient implementation

## Project Standards

### Code Style
- Follow Java naming conventions
- Use meaningful variable and method names
- Add Javadoc comments for all public classes and methods
- Use SLF4J for logging

### Security
- Always use BCrypt for password hashing
- Validate all user inputs
- Use custom exceptions for different error scenarios
- Never log sensitive information (passwords, tokens)

### Database
- Use JPA with Hibernate ORM
- Include audit timestamps (createdAt, updatedAt)
- Define unique constraints for sensitive fields

## Common Tasks

### Adding a New API Endpoint
1. Create a new method in AuthController
2. Add appropriate validation annotations
3. Call the corresponding service method
4. Document the endpoint with Javadoc
5. Test with cURL or Postman

### Modifying Password Requirements
Edit `PasswordValidator.java` and update the regular expressions and MIN_PASSWORD_LENGTH constant.

### Changing Database Configuration
Edit `application.yml` under `spring.datasource` section.

### Adding Logging
Use `log.info()`, `log.warn()`, `log.error()` from the injected logger.

## Testing

To run tests (when added):
```bash
mvn test
```

## Building for Production

```bash
mvn clean package -DskipTests
java -jar target/user-management-system-1.0.0.jar
```
