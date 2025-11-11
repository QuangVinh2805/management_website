package com.example.behethonggiasu.controller;

import com.example.behethonggiasu.models.Availability;
import com.example.behethonggiasu.request.AvailabilityRequest;
import com.example.behethonggiasu.services.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class AvailabilityController {
    @Autowired
    AvailabilityService availabilityService;

    @PostMapping("Availability/create")
    public Availability createAvailability(@RequestBody AvailabilityRequest request) {
        return availabilityService.createAvailability(request);
    }

    @PutMapping("Availability/update")
    public Availability updateAvailability(@RequestParam Long id, @RequestBody AvailabilityRequest request) {
        return availabilityService.updateAvailability(id, request);
    }

    @DeleteMapping("Availability/delete")
    public void deleteAvailability(@RequestParam Long id) {
        availabilityService.deleteAvailability(id);
    }

    @GetMapping("Availability/teacher")
    public List<Availability> getAvailabilitiesByTeacher(@RequestParam Long teacherId) {
        return availabilityService.getAvailabilitiesByTeacher(teacherId);
    }
}
