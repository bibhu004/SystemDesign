package com.system.notificaiton.service;

import org.springframework.stereotype.Service;

import com.system.notificaiton.Registry.FeatureRegistry;
import com.system.notificaiton.Registry.NotificaitonRegistry;
import com.system.notificaiton.dto.NotificationDTO;
import com.system.notificaiton.notification.Notification;

@Service
public class NotificationService {

    private NotificaitonRegistry notificaitonRegistry;
    private FeatureRegistry featureRegistry;

    public NotificationService(NotificaitonRegistry notificaitonRegistry, FeatureRegistry featureRegistry) {
        this.notificaitonRegistry = notificaitonRegistry;
        this.featureRegistry = featureRegistry;
    }

    public Notification sendNotificaiton(NotificationDTO notificationDTO) {
        String channel = notificationDTO.getChannel();
        Notification notification = notificaitonRegistry.getNotificaiton(channel);

        for (String feature : notificationDTO.getFeatures()) {
            notification = featureRegistry.getNotificaiton(feature, notification);
        }
        notification.sendMessage(notificationDTO.getMessage(), notificationDTO.getRecipient());
        return notification;
    }

}
