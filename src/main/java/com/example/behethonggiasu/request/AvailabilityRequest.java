package com.example.behethonggiasu.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class AvailabilityRequest {
    private Long teacherId;
    private String availableDay;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
