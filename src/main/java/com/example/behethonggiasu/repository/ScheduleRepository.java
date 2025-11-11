package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Schedule;
import com.example.behethonggiasu.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    @Query("SELECT s FROM Schedule s JOIN s.course c WHERE c.id IN (" +
            "SELECT e.course.id FROM Enrollment e WHERE e.student.id = :studentId" +
            ") ORDER BY s.startTime")
    List<Schedule> findSchedulesByStudentId(@Param("studentId") Long studentId);

    Schedule findByCourseId(Long courseId);

    List<Schedule> findScheduleByCourseId(Long courseId);

    @Query("SELECT sr.schedule FROM ScheduleRegistration sr WHERE sr.student.id = :studentId")
    List<Schedule> findAllByStudentId(@Param("studentId") Long studentId);

    List<Schedule> findSchedulesByTeacherId(Long teacherId);

    List<Schedule> findByCourseAndTeacher(Courses course, User teacher);

    List<Schedule> findByTeacher(User teacher);

}
