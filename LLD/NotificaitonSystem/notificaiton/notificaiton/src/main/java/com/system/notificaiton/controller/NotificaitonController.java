package com.system.notificaiton.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.system.notificaiton.dto.NotificationDTO;
import com.system.notificaiton.notification.Notification;
import com.system.notificaiton.service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class NotificaitonController {

    private NotificationService notificationService;

    public NotificaitonController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public ResponseEntity<Notification> postMethodName(@RequestBody NotificationDTO notificationDTO) {

        Notification notification = notificationService.sendNotificaiton(notificationDTO);

        return ResponseEntity.ok(notification);
    }

}
