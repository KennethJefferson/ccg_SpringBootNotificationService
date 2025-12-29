package com.codewithmosh.notification.service;

/**
 * NotificationService Interface
 *
 * This interface defines the contract for notification services.
 * It acts as an abstraction layer that decouples the notification
 * manager from specific notification implementations.
 *
 * Benefits of using interfaces:
 * 1. Loose Coupling - Classes depend on abstractions, not concrete implementations
 * 2. Easy Testing - Mock implementations can be used for unit testing
 * 3. Flexibility - Implementations can be swapped without changing dependent code
 * 4. Open/Closed Principle - New notification types can be added without
 *    modifying existing code
 *
 * Example Usage:
 * - EmailNotificationService implements this interface for email notifications
 * - SmsNotificationService implements this interface for SMS notifications
 * - PushNotificationService could implement this for push notifications
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
public interface NotificationService {

    /**
     * Sends a notification message through the specific channel.
     *
     * @param message The message content to be sent
     */
    void send(String message);
}
