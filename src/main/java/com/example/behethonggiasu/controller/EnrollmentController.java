package com.example.behethonggiasu.controller;


import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.services.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class EnrollmentController {
    @Autowired
    EnrollmentService enrollmentService;


//    @PostMapping("Courses/Student/Register")
//    public ResponseEntity<String> registerCourse(@RequestParam Long studentId, @RequestParam Long courseId) {
//        String message = enrollmentService.registerCourse(studentId, courseId);
//        return ResponseEntity.ok(message);
//    }

    @GetMapping("Course/Student")
    public ResponseEntity<List<Courses>> getCoursesByStudent(@RequestParam Long studentId) {
        List<Courses> courses = enrollmentService.getCoursesByStudentId(studentId);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("Course/GetStudents")
    public List<User> getStudentsByCourse(@RequestParam Long courseId) {
        return enrollmentService.getStudentsByCourseId(courseId);
    }
}
