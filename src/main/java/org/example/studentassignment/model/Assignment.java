package org.example.studentassignment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private Integer year;       // 1,2,3,4
    private Integer semester;// 1 or 2
    @Column(nullable = false)
    private String subject;

    private LocalDate deadline;

    private String teacherName; // snapshot

    @ManyToOne
    private User teacher;

    private boolean codeVisible;

    private String assignmentPdfPath;
}