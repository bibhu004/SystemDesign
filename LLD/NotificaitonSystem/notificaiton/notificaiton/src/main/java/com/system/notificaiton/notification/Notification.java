package com.system.notificaiton.notification;

public interface Notification {

    void sendMessage(String msg, String recipient);

    String getFeatures();

}
