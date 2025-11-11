package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignmentRepository  extends JpaRepository<Assignment, Long> {
    @Query(value = "SELECT * FROM assignments WHERE schedule_id = :scheduleId", nativeQuery = true)
    List<Assignment> findAllByCourseId(@Param("scheduleId") Long scheduleId);


}
