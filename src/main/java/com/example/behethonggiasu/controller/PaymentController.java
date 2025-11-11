package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.Payment;
import com.example.behethonggiasu.request.PaymentRequest;
import com.example.behethonggiasu.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Optional;

@RestController
@RequestMapping("/")
public class PaymentController {
    @Autowired
    PaymentService paymentService;


    @GetMapping("Payment/CheckPaymentStatus")
    public String checkPaymentStatus(@RequestParam Long studentId, @RequestParam Long courseId) {
        return paymentService.checkPaymentStatus(studentId, courseId);
    }
    @PostMapping("Payment/UpdateStatus")
    public ResponseEntity<String> createPaymentIfNotExists(
            @RequestParam Long studentId,
            @RequestParam Long courseId
    ) {
        paymentService.createPaymentIfNotExists(studentId, courseId);
        return ResponseEntity.ok("Thanh toán thành công!");
    }
}
