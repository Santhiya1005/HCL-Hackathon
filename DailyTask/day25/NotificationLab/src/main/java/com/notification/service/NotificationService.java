package com.notification.service;

import com.notification.sender.NotificationSender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender emailSender;
    private final NotificationSender smsSender;

    // Constructor Injection
    public NotificationService(
            NotificationSender emailSender,
            @Qualifier("smsNotificationSender")
            NotificationSender smsSender) {

        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void sendEmail(String message) {
        emailSender.sendNotification(message);
    }

    public void sendSms(String message) {
        smsSender.sendNotification(message);
    }
}
