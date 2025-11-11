package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.TeacherLevel;
import com.example.behethonggiasu.models.TeacherSalary;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.TeacherLevelRepository;
import com.example.behethonggiasu.repository.TeacherSalaryRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.TeacherSalaryRequest;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TeacherSalaryService {
    @Autowired
    TeacherSalaryRepository teacherSalaryRepository;

    @Autowired
    TeacherLevelRepository teacherLevelRepository;

    @Autowired
    UserRepository userRepository;
    //Lấy ra danh sách lương của tất cả giáo viên
    public ResponseEntity<List<TeacherSalary>> getAllTeacherSalary() {
        List<TeacherSalary> teacherSalary = teacherSalaryRepository.findAll();
        return ResponseEntity.ok(teacherSalary);
    }


    // 1. Lấy lương giáo viên theo teacherId, month, year
    public TeacherSalary getTeacherSalary(Long teacherId, Long month, Long year) {
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Giáo viên không tồn tại"));
        return teacherSalaryRepository.findByTeacherAndSalaryMonthAndSalaryYear(teacher, month, year);
    }

    // 2. Tạo mới lương cho giáo viên
    public TeacherSalary createTeacherSalary(TeacherSalaryRequest requestDTO) {
        // Lấy giáo viên và level
        User teacher = userRepository.findById(requestDTO.getTeacherId())
                .orElseThrow(() -> new IllegalArgumentException("Giáo viên không tồn tại"));

        if (teacher.getLevel() == null) {
            throw new IllegalArgumentException("Giáo viên chưa có trình độ được gán");
        }

        Float coefficient = teacher.getLevel().getSalaryCoefficient();
        Long totalSalary = (long) (requestDTO.getBaseSalary() * coefficient);

        TeacherSalary teacherSalary = TeacherSalary.builder()
                .teacher(teacher)
                .baseSalary(requestDTO.getBaseSalary())
                .salaryMonth(requestDTO.getSalaryMonth())
                .salaryYear(requestDTO.getSalaryYear())
                .totalSalary(totalSalary.intValue())
                .createdAt(LocalDateTime.now())
                .build();

        return teacherSalaryRepository.save(teacherSalary);
    }

    // 3. Cập nhật lương giáo viên
    public TeacherSalary updateTeacherSalary(Long salaryId, TeacherSalaryRequest requestDTO) {
        TeacherSalary existingSalary = teacherSalaryRepository.findById(salaryId)
                .orElseThrow(() -> new IllegalArgumentException("Lương không tồn tại"));

        User teacher = userRepository.findById(requestDTO.getTeacherId())
                .orElseThrow(() -> new IllegalArgumentException("Giáo viên không tồn tại"));

        if (teacher.getLevel() == null) {
            throw new IllegalArgumentException("Giáo viên chưa có trình độ được gán");
        }

        Float coefficient = teacher.getLevel().getSalaryCoefficient();
        Long totalSalary = (long) (requestDTO.getBaseSalary() * coefficient);

        existingSalary.setTeacher(teacher);
        existingSalary.setBaseSalary(requestDTO.getBaseSalary());
        existingSalary.setSalaryMonth(requestDTO.getSalaryMonth());
        existingSalary.setSalaryYear(requestDTO.getSalaryYear());
        existingSalary.setTotalSalary(totalSalary.intValue());

        return teacherSalaryRepository.save(existingSalary);
    }
}
