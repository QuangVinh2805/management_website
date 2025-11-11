package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.ScheduleRepository;
import com.example.behethonggiasu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class ScheduleService {
    @Autowired
    ScheduleRepository scheduleRepository;

    @Autowired
    CoursesRepository  coursesRepository;

    @Autowired
    UserRepository   userRepository;
    public List<Schedule> getStudentSchedule(Long studentId) {
        return scheduleRepository.findSchedulesByStudentId(studentId);
    }

    public List<Schedule> getSchedulesByCourseId(Long courseId) {
        return scheduleRepository.findScheduleByCourseId(courseId);
    }

    public List<Schedule> findSchedulesByTeacherId(Long teacherId) {
        return scheduleRepository.findSchedulesByTeacherId(teacherId);
    }
    // Thêm lịch học
    public Schedule addSchedule(Schedule schedule) {
        // Kiểm tra xem khóa học có tồn tại không
        if (coursesRepository.existsById(schedule.getCourse().getId()) &&
                userRepository.existsById(schedule.getTeacher().getId())) {

            // Kiểm tra xem khóa học và giáo viên có lịch học trùng không
            List<Schedule> existingSchedules = scheduleRepository.findByCourseAndTeacher(schedule.getCourse(), schedule.getTeacher());
            for (Schedule existingSchedule : existingSchedules) {
                if (isTimeConflict(existingSchedule, schedule)) {
                    throw new IllegalArgumentException("Lịch học trùng với lịch học hiện tại của giáo viên.");
                }
            }

            // Thêm lịch học mới
            return scheduleRepository.save(schedule);
        }
        throw new IllegalArgumentException("Khóa học hoặc giáo viên không hợp lệ.");
    }

    // Cập nhật lịch học
    public Schedule updateSchedule(Long id, Schedule scheduleDetails) {
        // Kiểm tra lịch học có tồn tại không
        Schedule schedule = scheduleRepository.findById(id).orElse(null);
        if (schedule == null) return null;

        // Kiểm tra xem khóa học và giáo viên có tồn tại không
        if (!coursesRepository.existsById(scheduleDetails.getCourse().getId()) ||
                !userRepository.existsById(scheduleDetails.getTeacher().getId())) {
            throw new IllegalArgumentException("Khóa học hoặc giáo viên không hợp lệ.");
        }

        boolean isTimeChanged = !schedule.getStartTime().equals(scheduleDetails.getStartTime()) ||
                !schedule.getEndTime().equals(scheduleDetails.getEndTime());

        boolean isTeacherChanged = !schedule.getTeacher().getId().equals(scheduleDetails.getTeacher().getId());
        boolean isCourseChanged = !schedule.getCourse().getId().equals(scheduleDetails.getCourse().getId());

        // Nếu thay đổi bất kỳ yếu tố nào có thể gây xung đột → kiểm tra trùng lịch
        if (isTimeChanged || isTeacherChanged || isCourseChanged) {
            // Dùng thông tin mới để tìm các lịch dạy của giáo viên
            List<Schedule> existingSchedules = scheduleRepository.findByTeacher(scheduleDetails.getTeacher());

            for (Schedule existingSchedule : existingSchedules) {
                // Bỏ qua chính lịch học đang cập nhật
                if (!existingSchedule.getId().equals(id) &&
                        isTimeConflict2(existingSchedule, scheduleDetails)) {
                    throw new IllegalArgumentException("Lịch học trùng với lịch đã có của giáo viên.");
                }
            }
        }

        // Cập nhật thông tin
        schedule.setCourse(scheduleDetails.getCourse());
        schedule.setTeacher(scheduleDetails.getTeacher());
        schedule.setStartTime(scheduleDetails.getStartTime());
        schedule.setEndTime(scheduleDetails.getEndTime());
        schedule.setLocation(scheduleDetails.getLocation());
        schedule.setDay(scheduleDetails.getDay());

        return scheduleRepository.save(schedule);
    }



    // Xóa lịch học
    public boolean deleteSchedule(Long id) {
        if (scheduleRepository.existsById(id)) {
            scheduleRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Kiểm tra sự trùng lặp về thời gian giữa 2 lịch học
    private boolean isTimeConflict(Schedule existingSchedule, Schedule newSchedule) {
        // Kiểm tra nếu thời gian bắt đầu hoặc kết thúc có sự trùng lặp
        return (newSchedule.getStartTime().isBefore(existingSchedule.getEndTime()) && newSchedule.getEndTime().isAfter(existingSchedule.getStartTime()));
    }

    private boolean isTimeConflict2(Schedule s1, Schedule s2) {
        return s1.getStartTime().isBefore(s2.getEndTime()) &&
                s2.getStartTime().isBefore(s1.getEndTime());
    }



}
