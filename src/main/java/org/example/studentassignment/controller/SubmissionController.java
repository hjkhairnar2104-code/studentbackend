package org.example.studentassignment.controller;

import org.example.studentassignment.payload.request.SubmissionRequest;
import org.example.studentassignment.payload.response.ApiResponse;
import org.example.studentassignment.payload.response.SubmissionResponse;
import org.example.studentassignment.service.SubmissionService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submission")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    // ===============================
    // STUDENT SUBMIT ASSIGNMENT
    // ===============================
    @PostMapping("/submit")
    public ApiResponse submit(@RequestBody SubmissionRequest request) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String studentEmail = auth.getName(); // 🔐 from JWT

        return new ApiResponse(
                true,
                submissionService.submitAssignment(
                        studentEmail,
                        request.getAssignmentId(),
                        request.getFilePath(),
                        request.getCodeLink()
                )
        );
    }

    // ===============================
    // TEACHER VIEW SUBMISSIONS
    // ===============================
    @GetMapping("/assignment/{assignmentId}")
    public List<SubmissionResponse> viewSubmissions(
            @PathVariable Long assignmentId
    ) {
        return submissionService.getSubmissionsByAssignmentDto(assignmentId);
    }

    // ===============================
    // TEACHER EVALUATE SUBMISSION
    // ===============================
    @PostMapping("/evaluate")
    public ApiResponse evaluateSubmission(
            @RequestParam Long submissionId,
            @RequestParam Integer marks,
            @RequestParam String remarks
    ) {
        return new ApiResponse(
                true,
                submissionService.evaluateSubmission(
                        submissionId,
                        marks,
                        remarks
                )
        );
    }

    // ===============================
    // STUDENT VIEW OWN MARKS
    // ===============================
    @GetMapping("/marks/{assignmentId}")
    public SubmissionResponse viewMarks(
            @PathVariable Long assignmentId
    ) {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String studentEmail = auth.getName();

        return submissionService.getStudentMarksDto(
                studentEmail,
                assignmentId
        );
    }
}
