package com.example.behethonggiasu.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Getter
@Setter
public class CoursesRequest {
    private String courseName;
    private String description;
    private Date startDate;
    private Date endDate;
    private Long teacherId;
    private String status;
    private Long tuitionFee;
}
