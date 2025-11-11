package com.example.behethonggiasu.controller;


import com.example.behethonggiasu.models.Notification;
import com.example.behethonggiasu.services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class NotificationController {
    @Autowired
    NotificationService notificationService;

    // API lấy thông báo của học viên
    @GetMapping("Notification/User")
    public ResponseEntity<List<Notification>> getNotificationsForUser(@RequestParam Long userId) {
        List<Notification> notifications = notificationService.getNotificationsForUser(userId);
        return ResponseEntity.ok(notifications);
    }
    @GetMapping("Notification/All")
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    // API tạo thông báo cho toàn bộ học viên
    @PostMapping("Notification/Create")
    public ResponseEntity<String> createNotificationForAllStudents(@RequestParam String title, @RequestParam String message) {
        notificationService.createNotificationForAllStudents(title, message);
        return ResponseEntity.ok("Thông báo đã được gửi đến toàn bộ học viên");
    }

    // API tạo thông báo cho toàn bộ học viên trong một khóa học
    @PostMapping("Notification/Create/Course")
    public ResponseEntity<String> createNotificationForCourseStudents(@RequestParam Long courseId, @RequestParam String title, @RequestParam String message) {
        notificationService.createNotificationForCourseStudents(courseId, title, message);
        return ResponseEntity.ok("Thông báo đã được gửi đến toàn bộ học viên của khóa học");
    }
}
