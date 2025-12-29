package com.codewithmosh.notification.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * Email Notification Service Implementation
 *
 * This class provides email-based notification functionality.
 * It implements the NotificationService interface, allowing it
 * to be used wherever a NotificationService is required.
 *
 * Annotations Used:
 * - @Service("email") - Marks this as a Spring-managed service bean with name "email"
 * - @Primary - Marks this as the default implementation when multiple beans exist
 *
 * Why @Service instead of @Component?
 * - @Service is a specialized @Component annotation
 * - It indicates that this class contains business logic
 * - Provides better semantic meaning in the codebase
 * - Both work the same technically (Spring creates beans for both)
 *
 * Why @Primary?
 * - When there are multiple implementations of NotificationService,
 *   Spring needs to know which one to use by default
 * - @Primary marks this implementation as the default choice
 * - This can be overridden using @Qualifier annotation
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
@Service("email")
@Primary
public class EmailNotificationService implements NotificationService {

    /**
     * Sends a notification via email channel.
     *
     * In a real application, this method would:
     * - Connect to an SMTP server
     * - Compose the email with proper headers
     * - Send the email to the recipient
     * - Handle delivery confirmations and errors
     *
     * @param message The message content to send via email
     */
    @Override
    public void send(String message) {
        System.out.println("[EMAIL] Sending email notification...");
        System.out.println("[EMAIL] Message: " + message);
        System.out.println("[EMAIL] Email sent successfully!\n");
    }
}
