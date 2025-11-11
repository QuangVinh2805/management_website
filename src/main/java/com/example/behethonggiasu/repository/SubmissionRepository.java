package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    @Query(value = "SELECT * FROM submissions WHERE assignment_id = :assignmentId", nativeQuery = true)
    List<Submission> findByAssignmentId(@Param("assignmentId") Long assignmentId);

    @Query(value = "SELECT s FROM Submission s WHERE s.student.id = :studentId AND s.assignment.id = :assignmentId")
    Submission findScoreByStudentIdAndAssignmentId(Long studentId, Long assignmentId);

}
