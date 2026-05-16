package com.example._MIS1058.service.impl;

import com.example._MIS1058.dto.NotificationRequest;
import com.example._MIS1058.model.Notification;
import com.example._MIS1058.service.NotificationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final List<Notification> notifications =
            new ArrayList<>();

    @Override
    public Notification createNotification(
            NotificationRequest request) {

        Notification notification = new Notification();

        notification.setId(UUID.randomUUID().toString());

        notification.setStudentId(request.getStudentId());

        notification.setType(request.getType());

        notification.setMessage(request.getMessage());

        notification.setCreatedAt(LocalDateTime.now());

        notification.setRead(false);

        switch (request.getType().toLowerCase()) {

            case "placement":
                notification.setPriority(3);
                break;

            case "result":
                notification.setPriority(2);
                break;

            default:
                notification.setPriority(1);
        }

        notifications.add(notification);

        return notification;
    }

    @Override
    public List<Notification> getAllNotifications() {

        return notifications;
    }

    @Override
    public List<Notification> getUnreadNotifications(
            Integer studentId) {

        return notifications.stream()
                .filter(n ->
                        n.getStudentId().equals(studentId)
                                && !n.isRead())
                .sorted(
                        Comparator.comparing(
                                Notification::getCreatedAt)
                                .reversed()
                )
                .collect(Collectors.toList());
    }

    @Override
    public Notification markAsRead(String id) {

        for (Notification notification : notifications) {

            if (notification.getId().equals(id)) {

                notification.setRead(true);

                return notification;
            }
        }

        return null;
    }

    @Override
    public void deleteNotification(String id) {

        notifications.removeIf(
                notification ->
                        notification.getId().equals(id)
        );
    }

    @Override
    public List<Notification> getTopPriorityNotifications(
            int count) {

        return notifications.stream()
                .sorted(
                        Comparator
                                .comparing(
                                        Notification::getPriority)
                                .reversed()
                                .thenComparing(
                                        Notification::getCreatedAt,
                                        Comparator.reverseOrder()
                                )
                )
                .limit(count)
                .collect(Collectors.toList());
    }
}