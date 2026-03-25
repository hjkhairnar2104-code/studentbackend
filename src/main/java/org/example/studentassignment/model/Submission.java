package org.example.studentassignment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"student_id", "assignment_id"}
        )
)
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;


    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    private String filePath;
    private String codeLink;
    private String status; // LATE / ON_TIME
    private LocalDate submittedDate;
    private Integer marks;
    private String remarks;

    // getters & setters
}
