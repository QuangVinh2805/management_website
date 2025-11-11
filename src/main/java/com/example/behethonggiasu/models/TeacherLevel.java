package com.example.behethonggiasu.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@Entity
@Table(name = "teacher_level")
@AllArgsConstructor
@NoArgsConstructor
@DynamicUpdate
@Builder
public class TeacherLevel {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 100)
    @NotNull
    @Column(name = "level_name", nullable = false, length = 100)
    private String levelName;

    @NotNull
    @Column(name = "salary_coefficient", nullable = false)
    private Float salaryCoefficient;

}