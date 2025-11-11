package com.example.behethonggiasu.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TeacherSalaryRequest {
    private Long teacherId;
    private Long baseSalary;
    private Long salaryMonth;
    private Long salaryYear;
}
