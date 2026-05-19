# User Management System - Spring Boot Application

A secure, robust, and reliable Spring Boot application for user management with registration and login endpoints using email and password authentication. Passwords are encrypted using BCrypt for maximum security.

## Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Request & Response Examples](#request--response-examples)
- [Password Requirements](#password-requirements)
- [Database Configuration](#database-configuration)
- [Security Features](#security-features)
- [Exception Handling](#exception-handling)
- [Code Documentation](#code-documentation)
- [Troubleshooting](#troubleshooting)

---

## Features

✅ **User Registration** - Create new user accounts with email and secure password
✅ **User Login** - Authenticate users with email and password
✅ **BCrypt Password Encryption** - Passwords are hashed with BCrypt (strength: 12)
✅ **Comprehensive Validation** - Email format and password strength validation
✅ **Global Exception Handling** - Centralized error management with meaningful messages
✅ **Local H2 Database** - Lightweight file-based database storage
✅ **RESTful API** - Clean and intuitive API design
✅ **Detailed Code Documentation** - Javadoc comments throughout the codebase
✅ **Logging** - SLF4J logging for debugging and monitoring
✅ **Transaction Management** - Database transactions for data integrity

---

## Project Structure

```
user-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/usermanagement/
│   │   │   ├── UserManagementApplication.java      # Main Spring Boot application class
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java             # BCrypt configuration
│   │   │   ├── controller/
│   │   │   │   └── AuthController.java             # REST API endpoints
│   │   │   ├── dto/
│   │   │   │   ├── RegisterRequest.java            # Registration request DTO
│   │   │   │   ├── LoginRequest.java               # Login request DTO
│   │   │   │   └── AuthResponse.java               # Authentication response DTO
│   │   │   ├── entity/
│   │   │   │   └── User.java                       # User JPA entity
│   │   │   ├── exception/
│   │   │   │   ├── UserAlreadyExistsException.java
│   │   │   │   ├── UserNotFoundException.java
│   │   │   │   ├── InvalidCredentialsException.java
│   │   │   │   ├── InvalidPasswordException.java
│   │   │   │   └── GlobalExceptionHandler.java     # Global exception handler
│   │   │   ├── repository/
│   │   │   │   └── UserRepository.java             # User data access layer
│   │   │   ├── service/
│   │   │   │   └── UserService.java                # User business logic
│   │   │   └── util/
│   │   │       └── PasswordValidator.java          # Password validation utility
│   │   └── resources/
│   │       └── application.yml                      # Application configuration
│   └── test/                                        # Test files (to be implemented)
├── pom.xml                                          # Maven configuration
├── .gitignore                                       # Git ignore rules
└── README.md                                        # This file
```

---

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17 or higher** - [Download Java](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- **Git** (optional) - For version control

### Verify Installation

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

---

## Installation & Setup

### Step 1: Clone or Extract the Project

If you have the project as a ZIP file, extract it. If using Git:

```bash
cd tw-mobile
```

### Step 2: Install Dependencies

Navigate to the project root directory and run:

```bash
mvn clean install
```

This command will:
- Download all required dependencies
- Compile the source code
- Run tests
- Package the application

### Step 3: Verify Setup

Ensure all dependencies are downloaded successfully. You should see:

```
[INFO] BUILD SUCCESS
```

---

## Running the Application

### Option 1: Using Maven

From the project root directory, run:

```bash
mvn spring-boot:run
```

### Option 2: Using Java (after building)

```bash
java -jar target/user-management-system-1.0.0.jar
```

### Verify Application Started

You should see output similar to:

```
2024-XX-XX XX:XX:XX.XXX  INFO --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8080

2024-XX-XX XX:XX:XX.XXX  INFO --- [main] c.u.UserManagementApplication          : Started UserManagementApplication in X.XXX seconds
```

### Access the Application

- **API Base URL**: `http://localhost:8080/api`
- **Health Check**: `http://localhost:8080/api/auth/health`
- **H2 Console** (Optional): `http://localhost:8080/h2-console` (only in development)

---

## API Endpoints

### 1. Register User

**Endpoint**: `POST /api/auth/register`

**Description**: Create a new user account

**Request Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "email": "user@example.com",
  "password": "Secure@Pass123",
  "confirmPassword": "Secure@Pass123"
}
```

**Success Response** (201 Created):
```json
{
  "status": 201,
  "message": "User registered successfully",
  "userId": 1,
  "email": "user@example.com",
  "success": true
}
```

**Error Response** (400 Bad Request):
```json
{
  "status": 400,
  "message": "Email is already registered. Please use a different email or login.",
  "success": false
}
```

---

### 2. Login User

**Endpoint**: `POST /api/auth/login`

**Description**: Authenticate a user with email and password

**Request Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "email": "user@example.com",
  "password": "Secure@Pass123"
}
```

**Success Response** (200 OK):
```json
{
  "status": 200,
  "message": "Login successful",
  "userId": 1,
  "email": "user@example.com",
  "success": true
}
```

**Error Response** (401 Unauthorized):
```json
{
  "status": 401,
  "message": "Invalid email or password. Please try again.",
  "success": false
}
```

**Error Response** (404 Not Found):
```json
{
  "status": 404,
  "message": "Email not found. Please register or check your email address.",
  "success": false
}
```

---

### 3. Health Check

**Endpoint**: `GET /api/auth/health`

**Description**: Check if the service is running

**Success Response** (200 OK):
```json
{
  "status": "UP",
  "message": "User Management Service is running"
}
```

---

## Request & Response Examples

### Using cURL

#### Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "MySecure@Pass123",
    "confirmPassword": "MySecure@Pass123"
  }'
```

#### Login a User
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "MySecure@Pass123"
  }'
```

#### Health Check
```bash
curl http://localhost:8080/api/auth/health
```

### Using Postman

1. **Create a new POST request**
2. **Set URL**: `http://localhost:8080/api/auth/register`
3. **Set Headers**: 
   - Key: `Content-Type`
   - Value: `application/json`
4. **Set Body** (raw JSON):
   ```json
   {
     "email": "test@example.com",
     "password": "Test@Password123",
     "confirmPassword": "Test@Password123"
   }
   ```
5. **Click Send**

---

## Password Requirements

All passwords must meet the following security requirements:

| Requirement | Details |
|-------------|---------|
| **Minimum Length** | 8 characters |
| **Uppercase Letter** | At least one uppercase letter (A-Z) |
| **Lowercase Letter** | At least one lowercase letter (a-z) |
| **Number** | At least one digit (0-9) |
| **Special Character** | At least one special character: `!@#$%^&*()_+-=[]{};:'",.< >?/\|\`~` |

### Valid Password Examples

✅ `MySecure@Pass123`
✅ `ValidPassword!456`
✅ `Str0ng#Security`

### Invalid Password Examples

❌ `short` - Too short, missing requirements
❌ `password123` - No uppercase letter, no special character
❌ `PASSWORD123!` - No lowercase letter
❌ `12345678` - No letters, no special character

---

## Database Configuration

### H2 Database

The application uses **H2 Database**, a lightweight, embedded SQL database.

**Configuration** (in `application.yml`):

```yaml
spring:
  datasource:
    url: jdbc:h2:file:./data/usermanagement
    username: sa
    password: (empty)
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: update
```

**Database Details**:
- **Type**: File-based (stored in `./data/usermanagement` directory)
- **Auto-creation**: Tables are automatically created on first run
- **Console**: Available at `http://localhost:8080/h2-console` (development only)

### Accessing H2 Console

1. Navigate to: `http://localhost:8080/h2-console`
2. **JDBC URL**: `jdbc:h2:file:./data/usermanagement`
3. **User Name**: `sa`
4. **Password**: (leave empty)
5. Click **Connect**

---

## Security Features

### 1. BCrypt Password Encryption

- **Algorithm**: BCrypt
- **Strength**: 12 iterations
- **Salt**: Automatically generated
- **Hash Length**: 60 characters
- **Security Level**: Industry-standard for password hashing

### 2. Password Validation

- Enforces strong password requirements
- Validates before storage
- Checks password confirmation during registration

### 3. Transaction Management

- Database operations are transactional
- Ensures data integrity
- Prevents partial updates

### 4. Exception Handling

- Custom exceptions for different scenarios
- Global exception handler for centralized error management
- Meaningful error messages for debugging

### 5. Validation

- Jakarta validation annotations on request DTOs
- Email format validation
- Field-level validation with error messages

---

## Exception Handling

The application includes comprehensive exception handling:

### Custom Exceptions

| Exception | HTTP Status | Scenario |
|-----------|------------|----------|
| `UserAlreadyExistsException` | 400 Bad Request | Email already registered |
| `UserNotFoundException` | 404 Not Found | User doesn't exist |
| `InvalidCredentialsException` | 401 Unauthorized | Wrong password |
| `InvalidPasswordException` | 400 Bad Request | Password doesn't meet requirements |
| `MethodArgumentNotValidException` | 400 Bad Request | Request validation fails |
| General `Exception` | 500 Internal Server Error | Unexpected errors |

### Error Response Format

```json
{
  "status": 400,
  "message": "Error description",
  "success": false
}
```

---

## Code Documentation

### Javadoc Comments

All classes, methods, and important fields include comprehensive Javadoc comments:

- **Class Documentation**: Describes purpose and usage
- **Method Documentation**: Explains parameters, return values, and exceptions
- **Field Documentation**: Clarifies the purpose of attributes

### Logging

SLF4J logging is used throughout the application:

```java
log.info("User registered successfully with ID: {}", userId);
log.warn("Login failed: Invalid credentials");
log.error("Unexpected error during registration", exception);
```

### Logging Configuration

```yaml
logging:
  level:
    org.springframework: INFO
    org.hibernate: WARN
    com.usermanagement: DEBUG
```

---

## Troubleshooting

### Issue: Port 8080 Already in Use

**Solution**: Change the port in `application.yml`:

```yaml
server:
  port: 8081
```

Then restart the application.

### Issue: Maven Build Fails

**Solution**: Clear the Maven cache:

```bash
mvn clean install
```

### Issue: Database Errors

**Solution**: Delete the database file and restart:

```bash
# On Windows
rmdir /s data

# On Linux/Mac
rm -rf data
```

### Issue: Password Validation Always Fails

**Ensure your password has**:
- At least 8 characters
- At least one uppercase letter
- At least one lowercase letter
- At least one number
- At least one special character

### Issue: Email Already Exists Error

**Solution**: Use a different email address or verify the user is not already registered:

```bash
# Check H2 console for existing users
# http://localhost:8080/h2-console
```

### Debug Mode

Enable debug logging by changing in `application.yml`:

```yaml
logging:
  level:
    com.usermanagement: DEBUG
```

---

## Development Notes

### Adding New Features

1. **Create DTOs** in `dto/` package for request/response
2. **Create Entities** in `entity/` package for database models
3. **Create Custom Exceptions** in `exception/` package if needed
4. **Create Repository Methods** in `repository/` interface
5. **Add Service Methods** in `service/` class
6. **Add Controller Endpoints** in `controller/` class

### Building for Production

```bash
mvn clean package -DskipTests
```

This creates a JAR file in the `target/` directory.

### Running as a Service

```bash
nohup java -jar target/user-management-system-1.0.0.jar &
```

---

## License

This project is provided as-is for educational and development purposes.

## Support

For issues or questions, refer to the code documentation or check the troubleshooting section.

---

**Last Updated**: May 2024
**Version**: 1.0.0
**Author**: User Management Team
