package com.example.behethonggiasu.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicUpdate;

import java.time.Instant;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "submissions")
@AllArgsConstructor
@NoArgsConstructor
@DynamicUpdate
@Builder
public class Submission {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

    private User student;

    @ColumnDefault("current_timestamp()")
    @Column(name = "submitted_at")
    private Date submittedAt;

    @Lob
    @Column(name = "file_url")
    private String fileUrl;

    @Column(name = "score")
    private Float score;

    @Lob
    @Column(name = "feedback")
    private String feedback;

}