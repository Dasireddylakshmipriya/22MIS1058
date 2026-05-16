package com.example._MIS1058.service;

import com.example._MIS1058.dto.NotificationRequest;
import com.example._MIS1058.model.Notification;

import java.util.List;

public interface NotificationService {

    Notification createNotification(NotificationRequest request);

    List<Notification> getAllNotifications();

    List<Notification> getUnreadNotifications(Integer studentId);

    Notification markAsRead(String id);

    void deleteNotification(String id);

    List<Notification> getTopPriorityNotifications(int count);
}