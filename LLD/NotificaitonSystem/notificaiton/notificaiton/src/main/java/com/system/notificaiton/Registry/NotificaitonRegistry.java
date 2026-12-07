package com.system.notificaiton.Registry;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.system.notificaiton.notification.Notification;

@Component
public class NotificaitonRegistry {

    private final Map<String, Notification> notifications;

    public NotificaitonRegistry(Map<String, Notification> notifications) {
        this.notifications = notifications;
    }

    public Notification getNotificaiton(String name) {
        return notifications.get(name);
    }

}
// @Component
// public class NotificationRegistry {

// private final Map<String, Notification> notifications;

// public NotificationRegistry(Map<String, Notification> notifications) {
// this.notifications = notifications;
// }

// public Notification getNotification(String name) {
// return notifications.get(name.toUpperCase());
// }
// }