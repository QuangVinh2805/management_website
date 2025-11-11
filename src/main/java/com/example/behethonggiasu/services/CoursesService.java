package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.Courses;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.CoursesRepository;
import com.example.behethonggiasu.repository.ScheduleRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.CoursesRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class CoursesService {

    @Autowired
     CoursesRepository coursesRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    ScheduleRepository scheduleRepository;

    public ResponseEntity<List<Courses>> listAllCourses() {
        List<Courses> listCourses = coursesRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));

        if (listCourses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(listCourses, HttpStatus.OK);
    }

    public ResponseEntity<Courses> findCourseByCoursesId(@RequestParam long id) {
        Courses courses = coursesRepository.findCoursesById(id);
        if (courses == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    public long getTuitionFee(Long courseId) {
        // Kiểm tra xem khóa học có tồn tại không
        Courses course = coursesRepository.findById(courseId).orElse(null);
        if (course == null) {
            throw new RuntimeException("Không tìm thấy khóa học với ID: " + courseId); // Nếu không tìm thấy khóa học, throw exception
        }
        return course.getTuitionFee(); // Trả về học phí của khóa học, kiểu long
    }
    public Courses createCourse(CoursesRequest courseRequest) {
        User teacher = userRepository.findById(courseRequest.getTeacherId()).orElse(null);  // Lấy giáo viên theo ID
        if (teacher == null) {
            throw new RuntimeException("Không tìm thấy giáo viên với ID: " + courseRequest.getTeacherId());
        }

        Courses course = new Courses();
        course.setCourseName(courseRequest.getCourseName());
        course.setDescription(courseRequest.getDescription());
        course.setStartDate(courseRequest.getStartDate());
        course.setEndDate(courseRequest.getEndDate());
        course.setTeacher(teacher);
        course.setStatus(courseRequest.getStatus());
        course.setTuitionFee(courseRequest.getTuitionFee());

        return coursesRepository.save(course);
    }

    // Cập nhật khóa học
    public Courses updateCourse(Long courseId, CoursesRequest courseRequest) {
        Courses existingCourse = coursesRepository.findCourseById(courseId);
        if (existingCourse != null) {
            User teacher = userRepository.findById(courseRequest.getTeacherId()).orElse(null);
            if (teacher == null) {
                throw new RuntimeException("Không tìm thấy giáo viên với ID: " + courseRequest.getTeacherId());
            }

            existingCourse.setCourseName(courseRequest.getCourseName());
            existingCourse.setDescription(courseRequest.getDescription());
            existingCourse.setStartDate(courseRequest.getStartDate());
            existingCourse.setEndDate(courseRequest.getEndDate());
            existingCourse.setTeacher(teacher);
            existingCourse.setStatus(courseRequest.getStatus());
            existingCourse.setTuitionFee(courseRequest.getTuitionFee());

            return coursesRepository.save(existingCourse);
        }
        return null;  // Không tìm thấy khóa học để cập nhật
    }

    // Xóa khóa học
    public boolean deleteCourse(Long courseId) {
        Courses existingCourse = coursesRepository.findCourseById(courseId);
        if (existingCourse != null) {
            coursesRepository.deleteById(courseId);
            return true;
        }
        return false;  // Không tìm thấy khóa học để xóa
    }


}
