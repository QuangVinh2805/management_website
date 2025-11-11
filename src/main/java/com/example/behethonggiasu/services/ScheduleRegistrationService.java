package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.*;
import com.example.behethonggiasu.repository.EnrollmentRepository;
import com.example.behethonggiasu.repository.ScheduleRegistrationRepository;
import com.example.behethonggiasu.repository.ScheduleRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.ScheduleRegistrationRequest;
import com.example.behethonggiasu.request.ScheduleRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleRegistrationService {
    @Autowired
    private ScheduleRegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    EnrollmentRepository enrollmentRepository;

    public String registerSchedule(ScheduleRegistrationRequest request) {
        // Kiểm tra đã đăng ký lịch này chưa
        if (registrationRepository.existsByStudentIdAndScheduleId(request.getStudentId(), request.getScheduleId())) {
            return "Học viên đã đăng ký lịch học này rồi.";
        }

        // Lấy dữ liệu học viên và lịch học
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học viên"));

        Schedule newSchedule = scheduleRepository.findById(request.getScheduleId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch học"));

        // Lấy khóa học tương ứng với lịch học
        Courses course = newSchedule.getCourse();

        // Kiểm tra lịch trùng với các khóa học đã đăng ký
        List<Enrollment> studentEnrollments = enrollmentRepository.findByStudent(student);
        for (Enrollment enrollment : studentEnrollments) {
            // Lấy tất cả lịch học của khóa học mà học viên đã đăng ký
            List<Schedule> existingSchedules = scheduleRepository.findScheduleByCourseId(enrollment.getCourse().getId());

            // Kiểm tra lịch học của khóa học hiện tại có trùng với lịch học mới
            for (Schedule existingSchedule : existingSchedules) {
                if (isOverlapping(existingSchedule.getStartTime(), existingSchedule.getEndTime(),
                        newSchedule.getStartTime(), newSchedule.getEndTime())) {
                    return "Lịch học trùng với một lịch học khác mà bạn đã đăng ký.";
                }
            }
        }

        // Nếu không trùng, thì đăng ký lịch học
        ScheduleRegistration registration = new ScheduleRegistration();
        registration.setStudent(student);
        registration.setSchedule(newSchedule);
        registration.setRegisteredAt(LocalDateTime.now());
        registrationRepository.save(registration);

        // Tạo bản ghi đăng ký khóa học (Enrollment)
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(new Date());
        enrollmentRepository.save(enrollment);

        return "Đăng ký lịch học và khóa học thành công!";
    }

    // Phương thức kiểm tra lịch học có chồng lên nhau hay không
    private boolean isOverlapping(LocalDateTime existingStart, LocalDateTime existingEnd,
                                  LocalDateTime newStart, LocalDateTime newEnd) {
        return (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart));
    }


    public List<ScheduleRequest> getStudentSchedule(Long studentId) {
        List<ScheduleRegistration> registrations = registrationRepository.findByStudentId(studentId);

        return registrations.stream().map(reg -> {
            Schedule schedule = reg.getSchedule();
            Courses course = schedule.getCourse();
            User teacher = schedule.getTeacher();

            return new ScheduleRequest(
                    course != null ? course.getCourseName() : "Unknown",
                    teacher != null ? teacher.getName() : "Unknown",
                    schedule.getStartTime(),
                    schedule.getEndTime(),
                    schedule.getLocation()
            );
        }).collect(Collectors.toList());
    }
}
