package org.example.studentassignment.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentResponse {

    private Long assignmentId;
    private String title;
    private String description;
    private Integer year;
    private Integer semester;
    private String subject;       // 🔥 NEW
    private String deadline;
    private String teacherName;
    private boolean codeVisible;
    private boolean hasPdf;
    private String pdfUrl;
}