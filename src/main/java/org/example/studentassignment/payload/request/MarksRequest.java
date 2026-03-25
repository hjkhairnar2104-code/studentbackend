package org.example.studentassignment.payload.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarksRequest {

    private Long submissionId;
    private Integer marks;
    private String remarks;
}
