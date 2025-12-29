# Spring Boot Notification Service

A flexible notification system demonstrating Spring IoC (Inversion of Control) and Dependency Injection concepts.

## Overview

This project is a beginner-friendly implementation showcasing core Spring Boot concepts:

- **Interface-based programming** for loose coupling
- **Constructor injection** (recommended approach)
- **Spring annotations** (`@Service`, `@Primary`, `@Qualifier`)
- **Spring IoC Container** (`ApplicationContext`)
- **Bean selection** when multiple implementations exist

## Project Structure

```
src/main/java/com/codewithmosh/notification/
├── NotificationServiceApplication.java    # Main application entry point
├── service/
│   ├── NotificationService.java           # Interface (contract)
│   ├── EmailNotificationService.java      # Email implementation (@Primary)
│   └── SmsNotificationService.java        # SMS implementation
└── manager/
    ├── NotificationManager.java           # Uses default (@Primary) service
    └── SmsNotificationManager.java        # Uses @Qualifier for SMS
```

## Key Concepts Demonstrated

### 1. Dependency Injection (DI)

Instead of classes creating their own dependencies:
```java
// BAD - Tight coupling
public class NotificationManager {
    private EmailNotificationService service = new EmailNotificationService();
}
```

We inject dependencies through constructors:
```java
// GOOD - Loose coupling
public class NotificationManager {
    private final NotificationService service;

    public NotificationManager(NotificationService service) {
        this.service = service;
    }
}
```

### 2. Interface-Based Programming

The `NotificationService` interface defines a contract:
```java
public interface NotificationService {
    void send(String message);
}
```

Multiple implementations can fulfill this contract without changing dependent code.

### 3. Spring Annotations

| Annotation | Purpose |
|------------|---------|
| `@Service` | Marks a class as a Spring-managed service bean |
| `@Primary` | Marks the default bean when multiple candidates exist |
| `@Qualifier` | Explicitly selects a specific bean by name |
| `@Autowired` | (Optional) Marks injection points (auto-detected for single constructors) |

### 4. Bean Selection

When multiple implementations exist:

```java
// EmailNotificationService is @Primary - used by default
@Service("email")
@Primary
public class EmailNotificationService implements NotificationService { }

// SmsNotificationService can be selected with @Qualifier
@Service("sms")
public class SmsNotificationService implements NotificationService { }

// Uses default (email)
public NotificationManager(NotificationService service) { }

// Uses SMS explicitly
public SmsManager(@Qualifier("sms") NotificationService service) { }
```

## Class Diagram

```
┌─────────────────────────┐
│ <<interface>>           │
│ NotificationService     │
├─────────────────────────┤
│ + send(message: String) │
└───────────▲─────────────┘
            │ implements
    ┌───────┴───────┐
    │               │
┌───┴───────────┐  ┌┴──────────────────┐
│ @Service      │  │ @Service("sms")   │
│ @Primary      │  │ SmsNotification   │
│ Email         │  │ Service           │
│ Notification  │  ├──────────────────┬┘
│ Service       │  │ + send(message)  │
├───────────────┤  └──────────────────┘
│ + send(msg)   │
└───────────────┘
        ▲
        │ uses
┌───────┴─────────────────┐
│ NotificationManager     │
├─────────────────────────┤
│ - notificationService   │
├─────────────────────────┤
│ + sendNotification(msg) │
└─────────────────────────┘
```

## Running the Application

### Prerequisites
- Java 23+
- Maven 3.9+

### Build & Run

```bash
# Navigate to project directory
cd Project_SpringBootNotificationService

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run

# Or run the JAR directly
java -jar target/notification-service-1.0.0.jar
```

### Run Tests

```bash
mvn test
```

## Expected Output

```
========================================
  Spring Boot Notification Service Demo
========================================

NotificationManager: Preparing to send notification...
[EMAIL] Sending email notification...
[EMAIL] Message: Welcome to Spring Boot!
[EMAIL] Email sent successfully!

NotificationManager: Preparing to send notification...
[EMAIL] Sending email notification...
[EMAIL] Message: Your order has been confirmed.
[EMAIL] Email sent successfully!

NotificationManager: Preparing to send notification...
[EMAIL] Sending email notification...
[EMAIL] Message: Payment received successfully.
[EMAIL] Email sent successfully!

========================================
  Demo Complete - IoC in Action!
========================================
```

## Exercises

Try these modifications to deepen your understanding:

1. **Switch the Primary Bean**
   - Move `@Primary` from `EmailNotificationService` to `SmsNotificationService`
   - Run the application and observe the change

2. **Add a Push Notification Service**
   - Create `PushNotificationService` implementing `NotificationService`
   - Use it with `@Qualifier` in a new manager class

3. **Constructor vs Setter Injection**
   - Create a version of `NotificationManager` using setter injection
   - Compare the two approaches

4. **Test with Mocks**
   - Create a mock implementation of `NotificationService`
   - Use it to test `NotificationManager` in isolation

## Key Takeaways

1. **Dependency Injection** separates object creation from object use
2. **Interfaces** decouple classes and enable flexibility
3. **Constructor injection** is the recommended approach in Spring
4. **@Primary** sets the default bean; **@Qualifier** overrides it
5. **Spring IoC Container** automatically manages object creation and wiring

## Technology Stack

- **Java**: 23
- **Spring Boot**: 3.4
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test

## Resources

- [Spring Framework Documentation](https://docs.spring.io/spring-framework/reference/)
- [Dependency Injection in Spring](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html)
- [Code With Mosh - Spring Boot Course](https://codewithmosh.com)

---

*This project is part of the Code With Mosh Spring Boot Course - Section 3: Dependency Injection*
