package com.codewithkarl.store;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("SMS Notification Service: " + message);
    }
}
