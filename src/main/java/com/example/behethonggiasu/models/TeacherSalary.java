package com.example.behethonggiasu.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "teacher_salary")
@AllArgsConstructor
@NoArgsConstructor
@DynamicUpdate
@Builder
public class TeacherSalary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private User teacher;

    @NotNull
    @Column(name = "base_salary", nullable = false)
    private Long baseSalary;

    @NotNull
    @Column(name = "salary_month", nullable = false)
    private Long salaryMonth;

    @NotNull
    @Column(name = "salary_year", nullable = false)
    private Long salaryYear;

    @ColumnDefault("current_timestamp()")
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "total_salary")
    private Integer totalSalary;

    public void setTeacherId(Long teacherId) {
    }
}