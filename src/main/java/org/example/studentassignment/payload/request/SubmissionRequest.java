package org.example.studentassignment.payload.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SubmissionRequest {

    private Long assignmentId;
    private String filePath;   // uploaded file path OR URL
    private String codeLink;   // github / drive link
}
