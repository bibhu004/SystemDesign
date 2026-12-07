package com.system.notificaiton.notificationFeature;

import com.system.notificaiton.notification.Notification;

public class EncriptionFeature extends NotificationFeature {

    public EncriptionFeature(Notification notification) {
        super(notification);
    }

    @Override
    public void sendMessage(String msg, String recipient) {
        msg = encript(msg);
        notificaiton.sendMessage(msg, recipient);
    }

    @Override
    public String getFeatures() {
        return notificaiton.getFeatures() + " message ENCRIPTED ";
    }

    public String encript(String msg) {
        // encription logic
        return msg;
    }

}
