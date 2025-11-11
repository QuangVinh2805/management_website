package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.Assignment;
import com.example.behethonggiasu.models.Submission;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.AssignmentRepository;
import com.example.behethonggiasu.repository.SubmissionRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.ScoreRequest;
import com.example.behethonggiasu.request.SubmissionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class SubmissionService {
    @Autowired
    SubmissionRepository submissionRepository;

    @Autowired
    UserRepository  userRepository;

    @Autowired
    AssignmentRepository assignmentRepository;


    public Submission submitAssignment(SubmissionRequest submissionRequest) {
        Assignment assignment = assignmentRepository.findById(submissionRequest.getAssignmentId())
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        User student = userRepository.findById(submissionRequest.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Submission submission = Submission.builder()
                .assignment(assignment)
                .student(student)
                .fileUrl(submissionRequest.getFileUrl())
                .submittedAt(new Date())
                .build();

        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByAssignmentId(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    public Submission getSubmissionScore(Long studentId, Long assignmentId) {
        return submissionRepository.findScoreByStudentIdAndAssignmentId(studentId, assignmentId);
    }


    public Submission gradeSubmission(Long submissionId, ScoreRequest request) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        submission.setScore(request.getScore());
        submission.setFeedback(request.getFeedback());

        return submissionRepository.save(submission);
    }
}
