package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.TeacherLevel;
import com.example.behethonggiasu.services.TeacherLevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class TeacherLevelController {
    @Autowired
    TeacherLevelService teacherLevelService;

    // Lấy danh sách trình độ giáo viên
    @GetMapping("Teacher/Level/All")
    public ResponseEntity<List<TeacherLevel>> getAllTeacherLevels() {
        List<TeacherLevel> teacherLevels = teacherLevelService.getAllTeacherLevels();
        return new ResponseEntity<>(teacherLevels, HttpStatus.OK);
    }

    // Tạo mới trình độ giáo viên
    @PostMapping("Teacher/Level/Create")
    public ResponseEntity<TeacherLevel> createTeacherLevel(@RequestBody TeacherLevel teacherLevel) {
        TeacherLevel createdLevel = teacherLevelService.createTeacherLevel(teacherLevel);
        return new ResponseEntity<>(createdLevel, HttpStatus.CREATED);
    }

    // Cập nhật trình độ giáo viên
    @PutMapping("Teacher/Level/Update")
    public ResponseEntity<TeacherLevel> updateTeacherLevel(@RequestParam Long id, @RequestBody TeacherLevel teacherLevel) {
        TeacherLevel updatedLevel = teacherLevelService.updateTeacherLevel(id, teacherLevel);
        return new ResponseEntity<>(updatedLevel, HttpStatus.OK);
    }

    // Xóa trình độ giáo viên
    @DeleteMapping("Teacher/Level/Delete")
    public ResponseEntity<String> deleteTeacherLevel(@RequestParam Long id) {
        teacherLevelService.deleteTeacherLevel(id);
        return new ResponseEntity<>("Trình độ đã bị xóa", HttpStatus.NO_CONTENT);
    }
}
