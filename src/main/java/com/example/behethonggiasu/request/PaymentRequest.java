package com.example.behethonggiasu.request;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long studentId;
    private Long courseId;
    private Long amount;
}
