package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.Assignment;
import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.repository.AssignmentRepository;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.ScheduleRepository;
import com.example.behethonggiasu.request.AssignmentRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AssignmentService {
    @Autowired
    AssignmentRepository assignmentRepository;

    @Autowired
    CoursesRepository coursesRepository;

    @Autowired
    ScheduleRepository scheduleRepository;

    public List<Assignment> getAssignmentsByScheduleId(Long scheduleId) {
        return assignmentRepository.findAllByCourseId(scheduleId);
    }

    public Assignment createAssignment(AssignmentRequest assignmentRequest) {
        Courses course = coursesRepository.findById(assignmentRequest.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Schedule schedule = null;
        if (assignmentRequest.getScheduleId() != null) {
            schedule = scheduleRepository.findById(assignmentRequest.getScheduleId())
                    .orElseThrow(() -> new RuntimeException("Schedule not found"));
        }

        Assignment assignment = Assignment.builder()
                .course(course)
                .schedule(schedule)
                .title(assignmentRequest.getTitle())
                .description(assignmentRequest.getDescription())
                .dueDate(assignmentRequest.getDueDate())
                .createdAt(new Date())
                .build();

        return assignmentRepository.save(assignment);
    }
}
