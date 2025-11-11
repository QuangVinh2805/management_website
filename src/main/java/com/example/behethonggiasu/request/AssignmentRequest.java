package com.example.behethonggiasu.request;

import lombok.Data;

import java.util.Date;

@Data
public class AssignmentRequest {
    private Long courseId;
    private Long scheduleId;
    private String title;
    private String description;
    private Date dueDate;
}
