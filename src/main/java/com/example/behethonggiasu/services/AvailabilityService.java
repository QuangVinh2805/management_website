package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.Availability;
import com.example.behethonggiasu.repository.AvailabilityRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.AvailabilityRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvailabilityService {
    @Autowired
    AvailabilityRepository availabilityRepository;

    @Autowired
    UserRepository userRepository;

    public Availability createAvailability(AvailabilityRequest request) {
        Availability availability = new Availability();
        availability.setTeacher(userRepository.findById(request.getTeacherId()).orElseThrow(() -> new RuntimeException("Teacher not found")));
        availability.setAvailableDay(request.getAvailableDay());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());
        return availabilityRepository.save(availability);
    }

    public Availability updateAvailability(Long id, AvailabilityRequest request) {
        Availability availability = availabilityRepository.findById(id).orElseThrow(() -> new RuntimeException("Availability not found"));
        availability.setAvailableDay(request.getAvailableDay());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());
        return availabilityRepository.save(availability);
    }

    public void deleteAvailability(Long id) {
        if (!availabilityRepository.existsById(id)) {
            throw new RuntimeException("Availability not found");
        }
        availabilityRepository.deleteById(id);
    }

    public List<Availability> getAvailabilitiesByTeacher(Long teacherId) {
        return availabilityRepository.findByTeacherId(teacherId);
    }
}
