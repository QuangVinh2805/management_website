package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.Assignment;
import com.example.behethonggiasu.request.AssignmentRequest;
import com.example.behethonggiasu.services.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class AssignmentController {
    @Autowired
    AssignmentService assignmentService;

    @GetMapping("Schedule/Assignment")
    public ResponseEntity<List<Assignment>> getAssignmentsBySchedule(@RequestParam Long scheduleId) {
        return ResponseEntity.ok(assignmentService.getAssignmentsByScheduleId(scheduleId));
    }

    @PostMapping("Courses/CreateAssignment")
    public ResponseEntity<Assignment> createAssignment(@RequestBody AssignmentRequest assignmentRequest) {
        return ResponseEntity.ok(assignmentService.createAssignment(assignmentRequest));
    }
}
