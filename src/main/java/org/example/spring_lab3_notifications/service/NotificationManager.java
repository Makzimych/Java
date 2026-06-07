package org.example.spring_lab3_notifications.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationManager {
    private final List<MessageService> messageServices; // Список всех сервисов

    @Autowired
    public NotificationManager(List<MessageService> messageServices) {
        this.messageServices = messageServices;
    }

    public void notify(String message, String recipient) {
        // Проходимся циклом по всем сервисам и отправляем сообщение
        messageServices.forEach(service -> service.sendMessage(message, recipient));
    }
}