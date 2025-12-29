package com.codewithmosh.notification;

import com.codewithmosh.notification.manager.NotificationManager;
import com.codewithmosh.notification.manager.SmsNotificationManager;
import com.codewithmosh.notification.service.EmailNotificationService;
import com.codewithmosh.notification.service.NotificationService;
import com.codewithmosh.notification.service.SmsNotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the Notification Service Application
 *
 * These tests verify that Spring IoC correctly manages beans and
 * performs dependency injection as expected.
 *
 * @author Code With Mosh - Spring Boot Course
 */
@SpringBootTest
class NotificationServiceApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private NotificationManager notificationManager;

    @Autowired
    private SmsNotificationManager smsNotificationManager;

    @Autowired
    private NotificationService defaultNotificationService;

    @Autowired
    @Qualifier("sms")
    private NotificationService smsNotificationService;

    @Autowired
    @Qualifier("email")
    private NotificationService emailNotificationService;

    @Test
    void contextLoads() {
        // Verify Spring context loads successfully
        assertNotNull(context);
    }

    @Test
    void allBeansAreCreated() {
        // Verify all expected beans exist in the IoC container
        assertNotNull(notificationManager);
        assertNotNull(smsNotificationManager);
        assertNotNull(defaultNotificationService);
        assertNotNull(smsNotificationService);
        assertNotNull(emailNotificationService);
    }

    @Test
    void emailServiceIsPrimary() {
        // Verify that EmailNotificationService is the primary (default) bean
        assertTrue(defaultNotificationService instanceof EmailNotificationService,
            "Default notification service should be EmailNotificationService (marked @Primary)");
    }

    @Test
    void qualifierSelectsCorrectBean() {
        // Verify @Qualifier correctly selects specific implementations
        assertTrue(smsNotificationService instanceof SmsNotificationService,
            "@Qualifier('sms') should select SmsNotificationService");
        assertTrue(emailNotificationService instanceof EmailNotificationService,
            "@Qualifier('email') should select EmailNotificationService");
    }

    @Test
    void notificationManagerUsesPrimaryService() {
        // NotificationManager should use the @Primary EmailNotificationService
        // This test verifies constructor injection with @Primary works
        assertNotNull(notificationManager);
        // The manager should work without throwing exceptions
        assertDoesNotThrow(() -> notificationManager.sendNotification("Test message"));
    }

    @Test
    void smsNotificationManagerUsesQualifiedService() {
        // SmsNotificationManager should use the @Qualifier("sms") SmsNotificationService
        assertNotNull(smsNotificationManager);
        // The manager should work without throwing exceptions
        assertDoesNotThrow(() -> smsNotificationManager.sendNotification("SMS test message"));
    }

    @Test
    void beansAreSingletonsByDefault() {
        // Verify that beans are singletons (same instance) by default
        NotificationService service1 = context.getBean("email", NotificationService.class);
        NotificationService service2 = context.getBean("email", NotificationService.class);

        assertSame(service1, service2,
            "Spring beans should be singletons by default (same instance)");
    }

    @Test
    void canGetBeansByName() {
        // Verify beans can be retrieved by their assigned names
        Object emailBean = context.getBean("email");
        Object smsBean = context.getBean("sms");

        assertNotNull(emailBean);
        assertNotNull(smsBean);
        assertTrue(emailBean instanceof EmailNotificationService);
        assertTrue(smsBean instanceof SmsNotificationService);
    }
}
