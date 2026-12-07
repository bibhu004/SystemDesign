package com.system.notificaiton.notificationFeature;

import com.system.notificaiton.notification.Notification;

public class LoggingFeature extends NotificationFeature {

    public LoggingFeature(Notification notification) {
        super(notification);
    }

    @Override
    public void sendMessage(String msg, String recipient) {
        log(msg);
        notificaiton.sendMessage(msg, recipient);
    }

    @Override
    public String getFeatures() {
        return notificaiton.getFeatures() + " message LOGGED ";
    }

    public void log(String msg) {
        // logging logic
    }

}
