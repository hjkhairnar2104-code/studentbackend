package org.example.studentassignment.controller;

import org.example.studentassignment.payload.request.AssignmentRequest;
import org.example.studentassignment.payload.response.ApiResponse;
import org.example.studentassignment.payload.response.AssignmentResponse;
import org.example.studentassignment.service.AssignmentService;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // ===============================
    // CREATE ASSIGNMENT
    // ===============================
    @PostMapping("/create")
    public ApiResponse createAssignment(
            @RequestBody AssignmentRequest request
    ) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return new ApiResponse(
                true,
                assignmentService.createAssignment(
                        email,
                        request.getTitle(),
                        request.getDescription(),
                        request.getYear(),
                        request.getSemester(),
                        request.getSubject(),
                        LocalDate.parse(request.getDeadline())
                )
        );
    }


    // ===============================
// DELETE ASSIGNMENT (TEACHER)
// ===============================
    @DeleteMapping("/{assignmentId}")
    public ApiResponse deleteAssignment(
            @PathVariable Long assignmentId
    ) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        assignmentService.deleteAssignment(assignmentId, email);
        return new ApiResponse(true, "Assignment deleted successfully");
    }
    // ===============================
    // CREATE WITH PDF
    // ===============================
    @PostMapping(
            value = "/create-with-pdf",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ApiResponse createWithPdf(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam Integer year,
            @RequestParam Integer semester,
            @RequestParam String subject,
            @RequestParam String deadline,
            @RequestParam MultipartFile pdf
    ) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return new ApiResponse(
                true,
                assignmentService.createAssignmentWithPdf(
                        email,
                        title,
                        description,
                        year,
                        semester,
                        subject,
                        LocalDate.parse(deadline),
                        pdf
                )
        );
    }

    // ===============================
    // TEACHER VIEW
    // ===============================
    @GetMapping("/teacher")
    public List<AssignmentResponse> viewForTeacher() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return assignmentService.getAssignmentsForTeacher(email);
    }

    // ===============================
    // STUDENT – SUBJECT DROPDOWN
    // ===============================
    @GetMapping("/student/subjects")
    public List<String> subjectsForStudent() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return assignmentService.getSubjectsForLoggedStudent(email);
    }

    // ===============================
    // STUDENT – ASSIGNMENTS BY SUBJECT
    // ===============================
    @GetMapping("/student/by-subject")
    public List<AssignmentResponse> bySubject(
            @RequestParam String subject
    ) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return assignmentService.getAssignmentsForStudentBySubject(email, subject);
    }

    @PostMapping("/unlock-code/{assignmentId}")
    public ApiResponse unlockCode(@PathVariable Long assignmentId) {
        return new ApiResponse(true,
                assignmentService.unlockCode(assignmentId));
    }

    @GetMapping("/code-visible/{assignmentId}")
    public boolean isCodeVisible(@PathVariable Long assignmentId) {
        return assignmentService.isCodeVisible(assignmentId);
    }
}