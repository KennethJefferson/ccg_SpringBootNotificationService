package com.codewithmosh.notification.manager;

import com.codewithmosh.notification.service.NotificationService;
import org.springframework.stereotype.Service;

/**
 * Notification Manager
 *
 * This class manages the sending of notifications through the notification system.
 * It demonstrates the power of dependency injection and loose coupling.
 *
 * Key Design Patterns:
 * - Dependency Injection (Constructor Injection)
 * - Programming to Interfaces (depends on NotificationService interface)
 * - Delegation Pattern (delegates actual sending to NotificationService)
 *
 * Constructor Injection Benefits:
 * 1. Dependencies are clearly visible in the constructor
 * 2. Dependencies cannot be null (required for object creation)
 * 3. Object is immediately usable after construction
 * 4. Enables immutability (fields can be final)
 * 5. Easier to test (dependencies can be mocked)
 *
 * Why use 'final' for the notificationService field?
 * - Ensures the dependency cannot be changed after construction
 * - Makes the object immutable and thread-safe
 * - Prevents accidental reassignment errors
 *
 * Note on @Autowired:
 * - In Spring Boot 3.x, @Autowired is NOT required for single-constructor classes
 * - Spring automatically uses the single constructor for dependency injection
 * - @Autowired is only needed when there are multiple constructors
 *
 * @author Code With Mosh - Spring Boot Course
 * @version 1.0.0
 */
@Service
public class NotificationManager {

    /**
     * The notification service used to send messages.
     * Marked as final to ensure immutability after construction.
     */
    private final NotificationService notificationService;

    /**
     * Constructs a NotificationManager with the given notification service.
     *
     * Spring IoC Container will:
     * 1. Find all beans that implement NotificationService
     * 2. Select the @Primary bean (EmailNotificationService) by default
     * 3. Inject it into this constructor automatically
     *
     * To use a specific implementation, use @Qualifier:
     * public NotificationManager(@Qualifier("sms") NotificationService notificationService)
     *
     * @param notificationService The notification service to use for sending messages
     */
    public NotificationManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Sends a notification using the configured notification service.
     *
     * This method:
     * 1. Receives the message to send
     * 2. Could perform pre-processing (logging, validation, etc.)
     * 3. Delegates to the injected NotificationService
     * 4. Could perform post-processing (confirmation, metrics, etc.)
     *
     * Because we depend on the NotificationService interface:
     * - We don't know (or care) if it's email, SMS, or another channel
     * - The actual implementation is determined by Spring IoC
     * - We can swap implementations without changing this code
     *
     * @param message The message to send as a notification
     */
    public void sendNotification(String message) {
        System.out.println("NotificationManager: Preparing to send notification...");
        notificationService.send(message);
    }
}
