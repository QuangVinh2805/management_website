package com.example.behethonggiasu.controller;


import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.services.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class ScheduleController {
    @Autowired
    ScheduleService scheduleService;

    @GetMapping("Schedule/Student")
    public ResponseEntity<List<Schedule>> getStudentSchedule(@RequestParam long studentId) {
        List<Schedule> schedules = scheduleService.getStudentSchedule(studentId);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("Course/GetSchedule")
    public ResponseEntity<List<Schedule>> getCourseSchedule(@RequestParam long courseId) {
        List<Schedule> schedules = scheduleService.getSchedulesByCourseId(courseId);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("Schedule/Teacher")
    public ResponseEntity<List<Schedule>> findSchedulesByTeacherId(@RequestParam long teacherId) {
        List<Schedule> schedules = scheduleService.findSchedulesByTeacherId(teacherId);
        return ResponseEntity.ok(schedules);
    }

    // API thêm lịch học
    @PostMapping("Schedule/Create")
    public ResponseEntity<Schedule> addSchedule(@Valid @RequestBody Schedule schedule) {
        Schedule newSchedule = scheduleService.addSchedule(schedule);
        return ResponseEntity.ok(newSchedule);
    }

    // API cập nhật lịch học
    @PutMapping("Schedule/Update")
    public ResponseEntity<Schedule> updateSchedule(@RequestParam Long id, @Valid @RequestBody Schedule schedule) {
        Schedule updatedSchedule = scheduleService.updateSchedule(id, schedule);
        if (updatedSchedule != null) {
            return ResponseEntity.ok(updatedSchedule);
        }
        return ResponseEntity.notFound().build();
    }

    // API xóa lịch học
    @DeleteMapping("Schedule/Delete")
    public ResponseEntity<Void> deleteSchedule(@RequestParam Long id) {
        boolean isDeleted = scheduleService.deleteSchedule(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
