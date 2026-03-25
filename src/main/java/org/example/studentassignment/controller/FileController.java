package org.example.studentassignment.controller;

import org.example.studentassignment.service.AssignmentService;
import org.example.studentassignment.service.SubmissionService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/file")
public class FileController {

    private final SubmissionService submissionService;
    private final AssignmentService assignmentService;

    public FileController(SubmissionService submissionService,
                          AssignmentService assignmentService) {
        this.submissionService = submissionService;
        this.assignmentService = assignmentService;
    }

    // ===============================
    // TEACHER DOWNLOAD ALL SUBMISSIONS ZIP
    // ===============================
    @GetMapping("/download/{assignmentId}")
    public ResponseEntity<Resource> downloadZip(@PathVariable Long assignmentId) {

        String zipPath = submissionService.downloadSubmissionsZip(assignmentId);

        if (zipPath == null) {
            return ResponseEntity.notFound().build();
        }

        File file = new File(zipPath);
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=" + file.getName())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    // ===============================
    // STUDENT DOWNLOAD ASSIGNMENT PDF
    // ===============================
    @GetMapping("/assignment-pdf/{assignmentId}")
    public ResponseEntity<Resource> downloadAssignmentPdf(
            @PathVariable Long assignmentId
    ) {

        String pdfPath = assignmentService.getAssignmentPdfPath(assignmentId);

        if (pdfPath == null) {
            return ResponseEntity.notFound().build();
        }

        File file = new File(pdfPath);
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=" + file.getName())
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @GetMapping("/assignment-pdf/view/{assignmentId}")
    public ResponseEntity<Resource> viewAssignmentPdf(
            @PathVariable Long assignmentId
    ) {

        String pdfPath = assignmentService.getAssignmentPdfPath(assignmentId);

        if (pdfPath == null) {
            return ResponseEntity.notFound().build();
        }

        File file = new File(pdfPath);
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                // 🔥 INLINE = VIEW, NOT DOWNLOAD
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + file.getName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}
