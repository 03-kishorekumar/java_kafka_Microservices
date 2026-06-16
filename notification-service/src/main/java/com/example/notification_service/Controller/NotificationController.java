package com.example.notification_service.Controller;

import com.example.notification_service.Entity.Notification;
import com.example.notification_service.Repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor

public class NotificationController {

    private final NotificationRepository notificationRepository;

    @GetMapping("/all")
    public List<Notification> getAllNotifications() {
        System.out.println("Getting all notifications" + notificationRepository.findAll());
        return notificationRepository.findAll();
    }

}
