package com.example.behethonggiasu.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "enrollments")
@AllArgsConstructor
@NoArgsConstructor
@DynamicUpdate
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class Enrollment {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

    private User student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @JoinColumn(name = "course_id")
    private Courses course;

    @Column(name = "enrolled_at")
    private Date enrolledAt;

    @Column(name = "grade")
    private Long grade;

}