package com.system.notificaiton.dto;

import java.util.List;

import lombok.Data;

@Data
public class NotificationDTO {

    private String recipient;
    private String message;
    private String channel;
    List<String> features;
}
