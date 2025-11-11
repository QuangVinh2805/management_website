package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.TeacherLevel;
import com.example.behethonggiasu.repository.TeacherLevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherLevelService {
    @Autowired
    TeacherLevelRepository teacherLevelRepository;

    public List<TeacherLevel> getAllTeacherLevels() {
        return teacherLevelRepository.findAll();
    }

    public TeacherLevel createTeacherLevel(TeacherLevel teacherLevel) {
        return teacherLevelRepository.save(teacherLevel);
    }

    public TeacherLevel updateTeacherLevel(Long id, TeacherLevel teacherLevel) {
        TeacherLevel existingLevel = teacherLevelRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Trình độ không tồn tại"));
        existingLevel.setLevelName(teacherLevel.getLevelName());
        existingLevel.setSalaryCoefficient(teacherLevel.getSalaryCoefficient());
        return teacherLevelRepository.save(existingLevel);
    }

    public void deleteTeacherLevel(Long id) {
        TeacherLevel existingLevel = teacherLevelRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Trình độ không tồn tại"));
        teacherLevelRepository.delete(existingLevel);
    }
}
