package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.models.ScheduleRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ScheduleRegistrationRepository extends JpaRepository<ScheduleRegistration, Long> {
    boolean existsByStudentIdAndScheduleId(Long studentId, Long scheduleId);

    List<ScheduleRegistration> findByStudentId(Long studentId);

}
