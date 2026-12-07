package com.system.notificaiton.notificationFeatureFactory;

import org.springframework.stereotype.Component;

import com.system.notificaiton.notification.Notification;
import com.system.notificaiton.notificationFeature.LoggingFeature;

@Component
public class LoggingFeatureFactory implements NotificationFeatureFactory {

    @Override
    public String getName() {
        return "LOGGING";
    }

    @Override
    public Notification build(Notification notification) {
        return new LoggingFeature(notification);
    }

}
