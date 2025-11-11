package com.example.behethonggiasu.controller;


import com.example.behethonggiasu.request.ScheduleRegistrationRequest;
import com.example.behethonggiasu.services.ScheduleRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ScheduleRegistrationController {
    @Autowired
    ScheduleRegistrationService scheduleRegistrationService;

    @PostMapping("Schedule/Student/Register")
    public ResponseEntity<String> register(@RequestBody ScheduleRegistrationRequest request) {
        String result = scheduleRegistrationService.registerSchedule(request);
        return ResponseEntity.ok(result);
    }
}
