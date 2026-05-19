# Quick Start Guide

## 1. Prerequisites
- Java 17+ 
- Maven 3.6+

## 2. Build the Project
```bash
mvn clean install
```

## 3. Run the Application
```bash
mvn spring-boot:run
```

## 4. Test the Endpoints

### Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "MyPassword@123",
    "confirmPassword": "MyPassword@123"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "MyPassword@123"
  }'
```

### Health Check
```bash
curl http://localhost:8080/api/auth/health
```

## 5. Password Requirements
- Minimum 8 characters
- At least one uppercase letter (A-Z)
- At least one lowercase letter (a-z)
- At least one number (0-9)
- At least one special character (!@#$%^&*()_+-=[]{};:'",.< >?/\|`~)

## Troubleshooting

**Port 8080 in use?** 
Change it in `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

**Build failing?**
```bash
mvn clean install -U
```

For detailed documentation, see [README.md](README.md)
