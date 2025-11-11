package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Enrollment;
import com.example.behethonggiasu.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CoursesRepository extends JpaRepository<Courses,Long> {
    @Query(value = "select c from Courses c where c.id = :id")
    Courses findCoursesById(@Param("id") Long id);

    Courses findCourseById(Long courseId);

    boolean existsById(Long id);

    List<Courses> findAll();
}
