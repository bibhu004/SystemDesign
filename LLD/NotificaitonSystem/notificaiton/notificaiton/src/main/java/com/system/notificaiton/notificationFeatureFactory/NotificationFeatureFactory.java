package com.system.notificaiton.notificationFeatureFactory;

import org.springframework.stereotype.Component;

import com.system.notificaiton.notification.Notification;

@Component
public interface NotificationFeatureFactory {

    String getName();

    Notification build(Notification notification);

}
