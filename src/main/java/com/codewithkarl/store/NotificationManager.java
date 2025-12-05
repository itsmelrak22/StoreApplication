package com.codewithkarl.store;

import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    private final NotificationService notificationService;

    public NotificationManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    public void sendNotification(String message, String recipient) {
        System.out.println("Notification Service: " + message);
        notificationService.send(message, recipient);
    }
}
