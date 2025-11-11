package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.Submission;
import com.example.behethonggiasu.request.ScoreRequest;
import com.example.behethonggiasu.request.SubmissionRequest;
import com.example.behethonggiasu.services.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class SubmissionController {

    @Autowired
    SubmissionService submissionService;

    @PostMapping("Assignment/Submit")
    public ResponseEntity<Submission> submitAssignment(@RequestBody SubmissionRequest submissionRequest) {
        return ResponseEntity.ok(submissionService.submitAssignment(submissionRequest));
    }

    @GetMapping("Assignment/SubmitAssignment")
    public ResponseEntity<List<Submission>> getSubmissionsByAssignment(@RequestParam Long assignmentId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByAssignmentId(assignmentId));
    }
    @GetMapping("Assignment/Score")
    public ResponseEntity<Submission> getScore(
            @RequestParam Long studentId,
            @RequestParam Long assignmentId) {

        return ResponseEntity.ok(submissionService.getSubmissionScore(studentId, assignmentId));
    }

    @PutMapping("Assignment/Score")
    public Submission gradeSubmission(@RequestParam Long id, @RequestBody ScoreRequest request) {
        return submissionService.gradeSubmission(id, request);
    }
}
