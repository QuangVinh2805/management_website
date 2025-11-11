package com.example.behethonggiasu.request;

import com.example.behethonggiasu.models.TeacherLevel;
import lombok.Data;

import java.util.Date;

@Data
public class UserRequest {
    private String username;
    private String password;
    private Date birthday;
    private String name;
    private String address;
    private String email;
    private String phone;
    private Long roleId;
    private Long levelId;
}
