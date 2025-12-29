package com.codewithmosh.notification;

import com.codewithmosh.notification.manager.NotificationManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Spring Boot Notification Service Application
 *
 * This application demonstrates Spring IoC (Inversion of Control) and
 * Dependency Injection concepts through a flexible notification system.
 *
 * Key Concepts Demonstrated:
 * - Interface-based programming for loose coupling
 * - Constructor injection (recommended approach)
 * - @Service annotation for business logic classes
 * - @Primary annotation for default bean selection
 * - @Qualifier annotation for specific bean selection
 * - Spring IoC Container (ApplicationContext)
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
@SpringBootApplication
public class NotificationServiceApplication {

    public static void main(String[] args) {
        // Run Spring Boot application and get the IoC Container
        ApplicationContext context = SpringApplication.run(NotificationServiceApplication.class, args);

        // Get the NotificationManager bean from the Spring IoC Container
        // Spring automatically injects the appropriate NotificationService implementation
        NotificationManager notificationManager = context.getBean(NotificationManager.class);

        System.out.println("\n========================================");
        System.out.println("  Spring Boot Notification Service Demo");
        System.out.println("========================================\n");

        // Send notifications using the injected service
        notificationManager.sendNotification("Welcome to Spring Boot!");
        notificationManager.sendNotification("Your order has been confirmed.");
        notificationManager.sendNotification("Payment received successfully.");

        System.out.println("\n========================================");
        System.out.println("  Demo Complete - IoC in Action!");
        System.out.println("========================================\n");
    }
}
