package com.codewithmosh.notification.manager;

import com.codewithmosh.notification.service.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * SMS Notification Manager
 *
 * This class demonstrates the use of @Qualifier annotation to inject
 * a SPECIFIC implementation when multiple beans of the same type exist.
 *
 * Key Concept: @Qualifier vs @Primary
 * - @Primary marks a DEFAULT bean to use when no qualifier is specified
 * - @Qualifier explicitly requests a SPECIFIC bean by name
 * - @Qualifier takes precedence over @Primary
 *
 * In this example:
 * - EmailNotificationService is marked @Primary (default)
 * - SmsNotificationService has the name "sms"
 * - Using @Qualifier("sms") overrides the default and injects SMS service
 *
 * When to use @Qualifier:
 * 1. When you need a specific implementation, not the default
 * 2. When different parts of your app need different implementations
 * 3. When configuring behavior for specific use cases
 *
 * Important: @Qualifier uses the bean NAME, not the class name
 * - Bean name is defined in @Service("sms") or @Component("sms")
 * - This is NOT tight coupling because we reference a name, not a class
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
@Service
public class SmsNotificationManager {

    private final NotificationService notificationService;

    /**
     * Constructs an SmsNotificationManager with the SMS notification service.
     *
     * The @Qualifier("sms") annotation tells Spring to inject the bean
     * with the name "sms" instead of the @Primary bean.
     *
     * Without @Qualifier: EmailNotificationService would be injected (default)
     * With @Qualifier("sms"): SmsNotificationService is explicitly injected
     *
     * @param notificationService The SMS notification service (selected by qualifier)
     */
    public SmsNotificationManager(@Qualifier("sms") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Sends a notification specifically via SMS.
     *
     * Because we used @Qualifier("sms"), this manager always uses
     * the SMS notification service, regardless of which service is @Primary.
     *
     * @param message The message to send via SMS
     */
    public void sendNotification(String message) {
        System.out.println("SmsNotificationManager: Sending via SMS channel...");
        notificationService.send(message);
    }
}
