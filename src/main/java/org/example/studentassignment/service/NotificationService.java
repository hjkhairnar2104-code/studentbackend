package org.example.studentassignment.service;

import org.example.studentassignment.model.Notification;
import org.example.studentassignment.model.User;
import org.example.studentassignment.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // CREATE NOTIFICATION
    public void notifyUser(User user, String message) {

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setMessage(message);
        notification.setReadStatus(false);
        notification.setCreatedAt(LocalDateTime.now());

        notificationRepository.save(notification);
    }

    // GET USER NOTIFICATIONS
    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // MARK AS READ
    public String markAsRead(Long notificationId) {

        Notification notification =
                notificationRepository.findById(notificationId).orElse(null);

        if (notification == null) {
            return "Notification not found";
        }

        notification.setReadStatus(true);
        notificationRepository.save(notification);

        return "Notification marked as read";
    }
}
