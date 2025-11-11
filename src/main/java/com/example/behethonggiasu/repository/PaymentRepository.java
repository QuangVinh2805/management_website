package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    @Modifying
    @Query("UPDATE Payment p SET p.amount = :amount, p.paidAt = :paidAt, p.status = 'paid' WHERE p.student.id = :studentId AND p.course.id = :courseId")
    void payForCourse(Long studentId, Long courseId, Long amount, Date paidAt);

    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.student.id = :studentId AND p.course.id = :courseId")
    Long sumPaidAmountByStudentAndCourse(Long studentId, Long courseId);

    @Query("SELECT p FROM Payment p WHERE p.student.id = :studentId AND p.course.id = :courseId")
    Optional<Payment> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT p.status FROM Payment p WHERE p.student.id = :studentId AND p.course.id = :courseId")
    String findPaymentStatus(@Param("studentId") Long studentId, @Param("courseId") Long courseId);


}
