package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Enrollment;
import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.EnrollmentRepository;
import com.example.behethonggiasu.repository.ScheduleRepository;
import com.example.behethonggiasu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    @Autowired
    EnrollmentRepository enrollmentRepository;

    @Autowired
    CoursesRepository coursesRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    ScheduleRepository scheduleRepository;

    // Đăng ký khóa học cho học viên
//    public String registerCourse(Long studentId, Long courseId) {
//        User student = userRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
//        Courses course = coursesRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
//
//        // Kiểm tra xem học viên đã đăng ký khóa học chưa
//        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
//            return "Bạn đã đăng ký khóa học này rồi.";
//        }
//
//        // Lấy tất cả lịch học của khóa học mà sinh viên đang muốn đăng ký
//        List<Schedule> newSchedules = scheduleRepository.findScheduleByCourseId(courseId);
//
//        // Kiểm tra xem sinh viên đã đăng ký khóa học nào có lịch trùng với khóa học này chưa
//        List<Enrollment> studentEnrollments = enrollmentRepository.findByStudent(student);
//        for (Enrollment enrollment : studentEnrollments) {
//            // Lấy lịch học của khóa học mà sinh viên đã đăng ký
//            List<Schedule> existingSchedules = scheduleRepository.findScheduleByCourseId(enrollment.getCourse().getId());
//
//            // Kiểm tra nếu lịch học của khóa học hiện tại trùng với lịch học đã đăng ký
//            for (Schedule existingSchedule : existingSchedules) {
//                for (Schedule newSchedule : newSchedules) {
//                    if (isSchedulesConflict(existingSchedule, newSchedule)) {
//                        return "Bạn không thể đăng ký khóa học này vì lịch học trùng với một khóa học bạn đã đăng ký.";
//                    }
//                }
//            }
//        }
//
//        // Tạo bản ghi đăng ký
//        Enrollment enrollment = new Enrollment();
//        enrollment.setStudent(student);
//        enrollment.setCourse(course);
//        enrollment.setEnrolledAt(new Date());
//
//        enrollmentRepository.save(enrollment);
//
//        return "Đăng ký khóa học thành công.";
//    }
    private boolean isSchedulesConflict(Schedule existingSchedule, Schedule newSchedule) {
        // Kiểm tra trùng lịch: nếu thời gian bắt đầu hoặc kết thúc trùng nhau
        return (existingSchedule.getStartTime().isBefore(newSchedule.getEndTime()) && existingSchedule.getEndTime().isAfter(newSchedule.getStartTime()));
    }

    public List<Courses> getCoursesByStudentId(Long studentId) {
        List<Enrollment> enrollments = enrollmentRepository.findCourseByStudentId(studentId);
        return enrollments.stream()
                .map(Enrollment::getCourse)
                .collect(Collectors.toList());
    }

    public List<User> getStudentsByCourseId(Long courseId) {
        return enrollmentRepository.findStudentsByCourseId(courseId);
    }

}
