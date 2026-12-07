package com.system.notificaiton.notification;

import org.springframework.stereotype.Component;

@Component("SMS")
public class SMSNotification implements Notification {

    @Override
    public void sendMessage(String msg, String recipient) {
        System.out.println(msg + "Sent");
    }

    @Override
    public String getFeatures() {
        return "SMS message";
    }

}
