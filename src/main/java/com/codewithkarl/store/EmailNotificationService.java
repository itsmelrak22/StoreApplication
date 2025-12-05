package com.codewithkarl.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationService implements NotificationService {

    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private String port;

    @Override
    public void send(String message,  String recipient) {
        System.out.println("Email Notification message: " + message);
        System.out.println("Email Notification recipient: " + recipient);
        System.out.println("Email Notification host: " + host);
        System.out.println("Email Notification port: " + port);
    }

}
