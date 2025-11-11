package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Lấy thông báo của một học viên
    List<Notification> findByUserId(Long userId);

    // Lấy thông báo của học viên trong một khóa học
    List<Notification> findByCourseId(Long courseId);

    // Lấy tất cả thông báo
    List<Notification> findAllByOrderByCreatedAtDesc();
}
