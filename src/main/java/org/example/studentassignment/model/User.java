package org.example.studentassignment.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String role;

    // STUDENT DATA
    private Integer year;
    private Integer semester;
    private LocalDate academicStartDate;
    private String branch;

    // PROFILE STATUS
    private Boolean profileComplete = false;

    // TEACHER PROFILE
    private String teacherSubject;
    private String profileLink;

    // ONE TEACHER → MANY ASSIGNMENTS
    @OneToMany(mappedBy = "teacher")
    private List<Assignment> assignments;

    // ONE STUDENT → MANY SUBMISSIONS
    @OneToMany(mappedBy = "student")
    private List<Submission> submissions;
}