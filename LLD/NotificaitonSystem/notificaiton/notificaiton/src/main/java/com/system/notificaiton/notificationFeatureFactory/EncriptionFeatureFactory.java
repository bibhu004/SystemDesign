package com.system.notificaiton.notificationFeatureFactory;

import org.springframework.stereotype.Component;

import com.system.notificaiton.notification.Notification;
import com.system.notificaiton.notificationFeature.EncriptionFeature;

@Component
public class EncriptionFeatureFactory implements NotificationFeatureFactory {

    @Override
    public String getName() {
        return "ENCRIPT";
    }

    @Override
    public Notification build(Notification notification) {
        return new EncriptionFeature(notification);
    }

}
