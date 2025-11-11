package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Enrollment;
import com.example.behethonggiasu.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    // Kiểm tra học viên đã đăng ký khóa học chưa
    boolean existsByStudentAndCourse(User student, Courses course);

    // Lấy thông tin đăng ký của học viên với khóa học
    Enrollment findByStudentAndCourse(User student, Courses course);

    List<Enrollment> findByStudent(User student);

    List<Enrollment> findCourseByStudentId(Long studentId);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT e.student FROM Enrollment e WHERE e.course.id = :courseId")
    List<User> findStudentsByCourseId(Long courseId);
}
