package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.request.UserRequest;
import com.example.behethonggiasu.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("Student/All")
    public ResponseEntity<List<User>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("Student/Create")
    public ResponseEntity<User> createStudent(@RequestBody UserRequest student) {
        return studentService.createStudent(student);
    }

    @PutMapping("Student/Update")
    public ResponseEntity<User> updateStudent(@RequestParam Long id, @RequestBody User updatedStudent) {
        User updated = studentService.updateStudent(id, updatedStudent);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("Student/Delete")
    public ResponseEntity<Void> deleteStudent(@RequestParam Long id) {
        boolean deleted = studentService.deleteStudent(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
