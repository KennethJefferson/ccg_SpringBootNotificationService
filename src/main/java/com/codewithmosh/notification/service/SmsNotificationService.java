package com.codewithmosh.notification.service;

import org.springframework.stereotype.Service;

/**
 * SMS Notification Service Implementation
 *
 * This class provides SMS-based notification functionality.
 * It implements the NotificationService interface, allowing it
 * to be used wherever a NotificationService is required.
 *
 * Annotations Used:
 * - @Service("sms") - Marks this as a Spring-managed service bean with name "sms"
 *
 * Bean Naming:
 * - The name "sms" can be used with @Qualifier to inject this specific implementation
 * - Example: @Qualifier("sms") NotificationService service
 *
 * Since this class is NOT marked with @Primary:
 * - It will only be used when explicitly requested via @Qualifier
 * - The EmailNotificationService (marked @Primary) is the default
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
@Service("sms")
public class SmsNotificationService implements NotificationService {

    /**
     * Sends a notification via SMS channel.
     *
     * In a real application, this method would:
     * - Connect to an SMS gateway (Twilio, AWS SNS, etc.)
     * - Format the message for SMS (character limits)
     * - Send the SMS to the recipient's phone number
     * - Handle delivery status callbacks
     *
     * @param message The message content to send via SMS
     */
    @Override
    public void send(String message) {
        System.out.println("[SMS] Sending SMS notification...");
        System.out.println("[SMS] Message: " + message);
        System.out.println("[SMS] SMS sent successfully!\n");
    }
}
