package com.example._MIS1058.controller;

import com.example._MIS1058.dto.NotificationRequest;
import com.example._MIS1058.model.Notification;
import com.example._MIS1058.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public Notification createNotification(
            @RequestBody NotificationRequest request) {

        return notificationService.createNotification(request);
    }

    @GetMapping
    public List<Notification> getAllNotifications() {

        return notificationService.getAllNotifications();
    }

    @GetMapping("/unread/{studentId}")
    public List<Notification> getUnreadNotifications(
            @PathVariable Integer studentId) {

        return notificationService.getUnreadNotifications(studentId);
    }

    @PutMapping("/read/{id}")
    public Notification markAsRead(
            @PathVariable String id) {

        return notificationService.markAsRead(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(
            @PathVariable String id) {

        notificationService.deleteNotification(id);

        return "Notification deleted successfully";
    }

    @GetMapping("/priority/top/{count}")
    public List<Notification> getTopNotifications(
            @PathVariable int count) {

        return notificationService
                .getTopPriorityNotifications(count);
    }

    @GetMapping("/")
    public String home() {

        return "Campus Notification System Running Successfully";
    }
}