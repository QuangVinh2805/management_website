package com.example.behethonggiasu.services;

import com.example.behethonggiasu.models.TeacherLevel;
import com.example.behethonggiasu.models.User;
import com.example.behethonggiasu.repository.TeacherLevelRepository;
import com.example.behethonggiasu.repository.UserRepository;
import com.example.behethonggiasu.request.LoginRequest;
import com.example.behethonggiasu.request.UserRequest;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JavaMailSender emailSender;

    @Autowired
    TeacherLevelRepository teacherLevelRepository;

    public ResponseEntity<List<User>> listAllUser() {
        // Sử dụng sắp xếp giảm dần theo `id`
        List<User> listUser = userRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));

        if (listUser.isEmpty()) {
            // Trả về NO_CONTENT nếu danh sách rỗng
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        // Trả về danh sách người dùng và trạng thái OK
        return new ResponseEntity<>(listUser, HttpStatus.OK);
    }
    public User findUser(@PathVariable("id") long id) {
        User contact = userRepository.findById(id);
        if (contact == null) {
            ResponseEntity.notFound().build();
        }
        return contact;
    }

    public User findUserById(@RequestParam("id") long id) {
        User contact = userRepository.findById(id);
        if (contact == null) {
            ResponseEntity.notFound().build();
        }
        return contact;
    }

    public ResponseEntity<User> findUserLogin(LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("Username and password are required");
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        User user = userRepository.findByUsername(username);
        if (user == null) {
            System.out.println("Username not found!");
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        if (user.getPassword().equals(password)) {
            if (user.getRoleId() == User.ROLE_ADMIN) {
                System.out.println("Hello ADMIN");
            } else if (user.getRoleId() == User.ROLE_TEACHER) {
                System.out.println("Hello TEACHER");
            } else if (user.getRoleId() == User.ROLE_STUDENT) {
                System.out.println("Hello STUDENT");
            } else {
                System.out.println("Unknown role");
            }

            return new ResponseEntity<>(user, HttpStatus.OK);
        } else {
            System.out.println("Password does not match");
            return new ResponseEntity<>(null, HttpStatus.UNAUTHORIZED);
        }
    }
    public void save(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User object cannot be null");
        }

        // Check that all required fields are not null or empty
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        if (user.getBirthday() == null) {
            throw new IllegalArgumentException("Birthday cannot be null");
        }
        if (user.getName() == null || user.getName().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (user.getAddress() == null || user.getAddress().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (user.getRoleId() < 0) { // Assuming roleId should be a non-negative value
            throw new IllegalArgumentException("Role ID cannot be negative");
        }
        if (user.getPhone() == null) { // Assuming phoneNumber should be a positive value
            throw new IllegalArgumentException("Phone number must be a positive number");
        }


        userRepository.save(user);
    }

    public ResponseEntity<User> updateUser(User user) {
        if (user == null) {
            return new ResponseEntity("Dữ liệu người dùng không hợp lệ.", HttpStatus.BAD_REQUEST);
        }

        if (user.getId() == null || user.getId() <= 0) {
            return new ResponseEntity("ID người dùng không hợp lệ.", HttpStatus.BAD_REQUEST);
        }

        User existingUser = userRepository.findById(user.getId()).orElse(null);
        if (existingUser == null) {
            return new ResponseEntity("Không tìm thấy người dùng với ID: " + user.getId(), HttpStatus.NOT_FOUND);
        }

        // Kiểm tra nếu username bị trùng (nhưng cho phép giữ nguyên username cũ)
        if (!existingUser.getUsername().equals(user.getUsername())) {
            if (userRepository.findByUsername(user.getUsername()) != null) {
                return new ResponseEntity("Username đã tồn tại.", HttpStatus.FORBIDDEN);
            }
        }

        // Nếu password là null hoặc trống, tạo mật khẩu mặc định
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword(existingUser.getPassword()); // Giữ lại mật khẩu cũ
        }

        // Cập nhật thông tin người dùng
        existingUser.setName(user.getName());
        existingUser.setPassword(user.getPassword());
        existingUser.setBirthday(user.getBirthday());
        existingUser.setPhone(user.getPhone());
        existingUser.setEmail(user.getEmail());
        existingUser.setAddress(user.getAddress());
        existingUser.setLevel(user.getLevel());
        existingUser.setUsername(user.getUsername());

        userRepository.save(existingUser);
        return new ResponseEntity<>(existingUser, HttpStatus.OK);
    }



    public ResponseEntity<User> createUser(UserRequest request) {
        if (request == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        User user = userRepository.findByUsername(request.getUsername());
        if (user != null) {
            String message = "User đã tồn tại: " + request.getUsername();
            System.out.println(message);
            return new ResponseEntity<>(null, HttpStatus.FORBIDDEN);
        }
        TeacherLevel level = teacherLevelRepository.findById(request.getLevelId()).orElse(null);

        user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .birthday(request.getBirthday())
                .name(request.getName())
                .address(request.getAddress())
                .email(request.getEmail())
                .phone(request.getPhone())
                .level(level)
                .roleId(request.getRoleId())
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


    public ResponseEntity<String> deleteUser(Long id) {
        Long userId = userRepository.findIdByUserId(id);
        if (userId == null) {
            String message = "user id not found";
            System.out.println(message + userId);
            return new ResponseEntity(message, HttpStatus.FORBIDDEN);

        }
        userRepository.deleteById(userId);
        return new ResponseEntity(HttpStatus.OK);
    }

    public List<User> getAllTeachers() {
        return userRepository.findByRoleId(2L); // 2 là role giáo viên
    }
}
