package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.TeacherLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherLevelRepository extends JpaRepository<TeacherLevel, Long> {
    TeacherLevel findLevelById(Long id);

}
