package org.example.studentassignment.payload.request;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;

    // ROLE_ADMIN / ROLE_TEACHER / ROLE_STUDENT
    private String role;

    // STUDENT ACADEMIC INFO
    private Integer year;
    private Integer semester;

}