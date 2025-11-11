package com.example.behethonggiasu.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.scheduling.annotation.Schedules;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "assignments")
@AllArgsConstructor
@NoArgsConstructor
@DynamicUpdate
@Builder
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Courses course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Schedule schedule;

    @Size(max = 100)
    @Column(name = "title", length = 100)
    private String title;

    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "due_date")
    private Date dueDate;

    @ColumnDefault("current_timestamp()")
    @Column(name = "created_at")
    private Date createdAt;

}