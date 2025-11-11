package com.example.behethonggiasu.services;


import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.UserRequest;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    UserRepository userRepository;

    @Autowired
    private JavaMailSender emailSender;

    public List<User> getAllStudents() {
        return userRepository.findByRoleId((long) User.ROLE_STUDENT);
    }

//    public User createStudent(User student) {
//        student.setRoleId((long) User.ROLE_STUDENT);
//        return userRepository.save(student);
//    }
    public ResponseEntity<User> createStudent(UserRequest student) {
        if (student == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        student.setRoleId((long) User.ROLE_STUDENT);
        User user = userRepository.findByUsername(student.getUsername());
        if (user != null) {
            String message = "User đã tồn tại: " + student.getUsername();
            System.out.println(message);
            return new ResponseEntity<>(null, HttpStatus.FORBIDDEN);
        }
        user = User.builder()
                .username(student.getUsername())
                .password(student.getPassword())
                .birthday(student.getBirthday())
                .name(student.getName())
                .address(student.getAddress())
                .email(student.getEmail())
                .phone(student.getPhone())
                .roleId(student.getRoleId())
                .build();

        // Generate a random password
        String randomPassword = RandomStringUtils.randomAlphanumeric(8);

        // Update the user's password
        user.setPassword(randomPassword); // You might want to hash this before saving to the database

        // Send email with the random password
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("vinhdaumoi2805.com");
        message.setTo(user.getEmail());
        message.setSubject("Thông báo");
        message.setText("Chúc mừng bạn đã đăng ký tài khoản thành công. Mật khẩu của bạn là: " + randomPassword);
        emailSender.send(message);
        userRepository.save(user);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    public User getStudentById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null && user.getRoleId().equals((long) User.ROLE_STUDENT)) {
            return user;
        }
        return null;
    }

    public User updateStudent(Long id, User updatedStudent) {
        User student = getStudentById(id);
        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setBirthday(updatedStudent.getBirthday());
            student.setAddress(updatedStudent.getAddress());
            student.setEmail(updatedStudent.getEmail());
            student.setPhone(updatedStudent.getPhone());
            student.setUsername(updatedStudent.getUsername());
            return userRepository.save(student);
        }
        return null;
    }

    public boolean deleteStudent(Long id) {
        User student = getStudentById(id);
        if (student != null) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
