package com.system.notificaiton.notificationFeature;

import com.system.notificaiton.notification.Notification;

public abstract class NotificationFeature implements Notification {

    protected Notification notificaiton;

    public NotificationFeature(Notification notification) {
        this.notificaiton = notification;
    }
}
