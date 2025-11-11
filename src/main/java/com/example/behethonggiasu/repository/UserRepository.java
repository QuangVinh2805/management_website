package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findTeacherById(long id);

    User findById(long id);
    User findByUsername (String username);
    @Query(value = "select u.id from User u where u.id = :id",nativeQuery = false)
    Long findIdByUserId(@Param("id") Long id);

    @Query(value = "select u from User u where u.id = :id",nativeQuery = false)
    User findByUserId(Long id);

    List<User> findByRoleId(Long roleId);

    boolean existsById(Long id);

    @Query("SELECT u FROM User u WHERE u.id IN (SELECT e.student.id FROM Enrollment e WHERE e.course.id = :courseId)")
    List<User> findStudentsByCourseId(Long courseId);

}
