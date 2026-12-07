package com.system.notificaiton.Registry;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Component;

import com.system.notificaiton.notification.Notification;
import com.system.notificaiton.notificationFeatureFactory.NotificationFeatureFactory;

@Component
public class FeatureRegistry {

    HashMap<String, NotificationFeatureFactory> featureFactory = new HashMap<>();

    public FeatureRegistry(List<NotificationFeatureFactory> featureFactory) {
        for (NotificationFeatureFactory nff : featureFactory) {
            this.featureFactory.put(nff.getName(), nff);
        }
    }

    public Notification getNotificaiton(String name, Notification notification) {
        NotificationFeatureFactory nff = featureFactory.get(name);

        return nff.build(notification);
    }

}
