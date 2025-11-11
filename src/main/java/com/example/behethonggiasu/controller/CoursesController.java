package com.example.behethonggiasu.controller;


import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.request.CoursesRequest;
import com.example.behethonggiasu.services.CoursesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class CoursesController {
    @Autowired
    CoursesService coursesService;

    @RequestMapping(value = "Student/Courses", method = RequestMethod.GET)
    public ResponseEntity<List<Courses>> listAllCourses(){
        return coursesService.listAllCourses();
    }
    @RequestMapping(value = "Student/Courses/{id}", method = RequestMethod.GET)
    public ResponseEntity<Courses> findCourseByCoursesId(@PathVariable long id){
        return coursesService.findCourseByCoursesId(id);
    }

    @GetMapping("Payment/Info")
    public long getTuitionFee(@RequestParam Long courseId) {
        return coursesService.getTuitionFee(courseId); // Trả về học phí của khóa học dưới dạng long
    }
    // API tạo khóa học
    @PostMapping("Courses/Create")
    public ResponseEntity<?> createCourse(@RequestBody CoursesRequest courseRequest) {
        try {
            return new ResponseEntity<>(coursesService.createCourse(courseRequest), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // API cập nhật khóa học
    @PutMapping("Courses/Update")
    public ResponseEntity<?> updateCourse(@RequestParam Long id, @RequestBody CoursesRequest courseRequest) {
        try {
            Courses updatedCourse = coursesService.updateCourse(id, courseRequest);
            if (updatedCourse == null) {
                return new ResponseEntity<>("Khóa học không tồn tại", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // API xóa khóa học
    @DeleteMapping("Courses/Delete")
    public ResponseEntity<?> deleteCourse(@RequestParam Long id) {
        boolean deleted = coursesService.deleteCourse(id);
        if (deleted) {
            return new ResponseEntity<>("Khóa học đã được xóa", HttpStatus.OK);
        }
        return new ResponseEntity<>("Khóa học không tồn tại", HttpStatus.NOT_FOUND);
    }



}
