package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Notification;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.NotificationRepository;
import com.example.behethonggiasu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    @Autowired
    NotificationRepository notificationRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    CoursesRepository coursesRepository;

    // Lấy thông báo của học viên
    public List<Notification> getNotificationsForUser(Long userId) {
        return notificationRepository.findByUserId(userId);
    }
    // Lấy tất cả thông báo
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }

    // Tạo thông báo cho toàn bộ học viên
    public void createNotificationForAllStudents(String title, String message) {
        List<User> allStudents = userRepository.findByRoleId(3L);
        for (User student : allStudents) {
            Notification notification = new Notification();
            notification.setUser(student);
            notification.setTitle(title);
            notification.setMessage(message);
            notification.setCreatedAt(LocalDateTime.now());
            notificationRepository.save(notification);
        }
    }

    // Tạo thông báo cho toàn bộ học viên trong một khóa học
    public void createNotificationForCourseStudents(Long courseId, String title, String message) {
        List<User> studentsInCourse = userRepository.findStudentsByCourseId(courseId);
        for (User student : studentsInCourse) {
            Notification notification = new Notification();
            notification.setUser(student);
            notification.setTitle(title);
            notification.setMessage(message);
            notification.setCourse(coursesRepository.findCourseById(courseId));
            notification.setCreatedAt(LocalDateTime.now());
            notificationRepository.save(notification);
        }
    }
}
