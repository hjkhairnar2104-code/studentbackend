package org.example.studentassignment.controller;

import org.example.studentassignment.model.Notification;
import org.example.studentassignment.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // VIEW MY NOTIFICATIONS
    @GetMapping("/{userId}")
    public List<Notification> getNotifications(@PathVariable Long userId) {
        return notificationService.getUserNotifications(userId);
    }

    // MARK NOTIFICATION AS READ
    @PostMapping("/read/{notificationId}")
    public String markAsRead(@PathVariable Long notificationId) {
        return notificationService.markAsRead(notificationId);
    }
}
