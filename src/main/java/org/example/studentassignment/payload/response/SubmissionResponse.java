package org.example.studentassignment.payload.response;

import lombok.*;

import java.time.LocalDate;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionResponse {

    private Long submissionId;
    private String studentName;
    private String studentEmail;
    private String filePath;
    private String codeLink;
    private Integer marks;
    private String remarks;
}
