package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.TeacherSalary;
import com.example.behethonggiasu.request.TeacherSalaryRequest;
import com.example.behethonggiasu.services.TeacherSalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class TeacherSalaryController {
    @Autowired
    TeacherSalaryService teacherSalaryService;
    //API hiển thị danh sách lương của tất cả giáo viên
    @GetMapping("Teacher/Salary/All")
    public ResponseEntity<List<TeacherSalary>> getAllTeacherSalary() {
        return teacherSalaryService.getAllTeacherSalary();

    }


    // API hiển thị lương của giáo viên
    @GetMapping("Teacher/Salary")
    public ResponseEntity<TeacherSalary> getTeacherSalary(@RequestParam Long teacherId, @RequestParam Long month, @RequestParam Long year) {
        TeacherSalary teacherSalary = teacherSalaryService.getTeacherSalary(teacherId, month, year);
        return new ResponseEntity<>(teacherSalary, HttpStatus.OK);
    }

    // API tạo lương cho giáo viên
    @PostMapping("Teacher/Salary/Create")
    public ResponseEntity<String> createTeacherSalary(@RequestBody TeacherSalaryRequest requestDTO) {
        TeacherSalary teacherSalary = teacherSalaryService.createTeacherSalary(requestDTO);
        return new ResponseEntity<>("Lương đã được tạo, tổng lương: " + teacherSalary.getTotalSalary(), HttpStatus.CREATED);
    }

    // API cập nhật lương cho giáo viên
    @PutMapping("Teacher/Salary/Update")
    public ResponseEntity<String> updateTeacherSalary(@RequestParam Long salaryId, @RequestBody TeacherSalaryRequest requestDTO) {
        TeacherSalary teacherSalary = teacherSalaryService.updateTeacherSalary(salaryId, requestDTO);
        return new ResponseEntity<>("Cập nhật lương thành công, tổng lương: " + teacherSalary.getTotalSalary(), HttpStatus.OK);
    }
}
