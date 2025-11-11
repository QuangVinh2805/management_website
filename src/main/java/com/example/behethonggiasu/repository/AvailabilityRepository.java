package com.example.behethonggiasu.repository;

import com.example.behethonggiasu.models.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    List<Availability> findByTeacherId(long teacherId);
}
