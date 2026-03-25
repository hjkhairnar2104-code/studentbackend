package org.example.studentassignment.payload.request;

import lombok.Data;

@Data
public class AssignmentRequest {

    private String title;
    private String description;
    private Integer year;
    private Integer semester;
    private String subject;
    private String deadline;
}