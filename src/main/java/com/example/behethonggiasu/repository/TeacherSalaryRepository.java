package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.TeacherSalary;
import com.example.behethonggiasu.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherSalaryRepository extends JpaRepository<TeacherSalary, Long> {
    TeacherSalary findByTeacherAndSalaryMonthAndSalaryYear(User teacher, Long salaryMonth, Long salaryYear);

}
