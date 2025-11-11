package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.Payment;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.EnrollmentRepository;
import com.example.behethonggiasu.repository.PaymentRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.PaymentRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Service
public class PaymentService {
    @Autowired
    PaymentRepository paymentRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    CoursesRepository coursesRepository;

    @Autowired
    EnrollmentRepository enrollmentRepository;

    public String checkPaymentStatus(Long studentId, Long courseId) {
        String status = paymentRepository.findPaymentStatus(studentId, courseId);
        if (status == null) {
            return "unpaid"; // Không có bản ghi => mặc định là chưa thanh toán
        }
        return status;
    }
    public void createPaymentIfNotExists(Long studentId, Long courseId) {
        Optional<Payment> optionalPayment = paymentRepository.findByStudentIdAndCourseId(studentId, courseId);

        if (optionalPayment.isPresent()) {
            Payment payment = optionalPayment.get();
            if (!"paid".equals(payment.getStatus())) {
                payment.setStatus("paid");
                payment.setPaidAt(LocalDateTime.now());
                paymentRepository.save(payment);
            }
            // Nếu đã "paid" rồi thì không làm gì cả (hoặc bạn có thể throw lỗi tùy yêu cầu)
        } else {
            Payment payment = new Payment();

            User student = userRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy học viên với id " + studentId));

            Courses course = coursesRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với id " + courseId));

            payment.setStudent(student);
            payment.setCourse(course);
            payment.setAmount(course.getTuitionFee());
            payment.setExpectedAmount(course.getTuitionFee());
            payment.setStatus("paid");
            payment.setPaidAt(LocalDateTime.now());

            paymentRepository.save(payment);
        }
    }

}
