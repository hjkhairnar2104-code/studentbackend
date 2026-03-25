package org.example.studentassignment.service;

import org.example.studentassignment.model.Assignment;
import org.example.studentassignment.model.Submission;
import org.example.studentassignment.model.User;
import org.example.studentassignment.payload.response.SubmissionResponse;
import org.example.studentassignment.repository.AssignmentRepository;
import org.example.studentassignment.repository.SubmissionRepository;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public SubmissionService(
            SubmissionRepository submissionRepository,
            AssignmentRepository assignmentRepository,
            UserRepository userRepository
    ) {
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    // ===============================
    // STUDENT SUBMIT ASSIGNMENT
    // ===============================
    public String submitAssignment(
            String studentEmail,
            Long assignmentId,
            String filePath,
            String codeLink
    ) {
        User student =
                userRepository.findByEmail(studentEmail).orElse(null);

        Assignment assignment =
                assignmentRepository.findById(assignmentId).orElse(null);

        if (student == null || assignment == null) {
            return "Invalid student or assignment";
        }

        Submission submission = new Submission();
        submission.setStudent(student);
        submission.setAssignment(assignment);
        submission.setFilePath(filePath);
        submission.setCodeLink(codeLink);

        submissionRepository.save(submission);

        return "Assignment submitted successfully";
    }


    // ===============================
// TEACHER DOWNLOAD ALL SUBMISSIONS AS ZIP
// ===============================
    public String downloadSubmissionsZip(Long assignmentId) {

        List<Submission> submissions =
                submissionRepository.findByAssignmentId(assignmentId);

        if (submissions.isEmpty()) {
            return null;
        }

        String zipDir = "uploads/zips/";
        new File(zipDir).mkdirs();

        String zipPath = zipDir + "assignment_" + assignmentId + "_submissions.zip";

        try (ZipOutputStream zos =
                     new ZipOutputStream(new FileOutputStream(zipPath))) {

            for (Submission submission : submissions) {

                if (submission.getFilePath() == null) continue;

                File file = new File(submission.getFilePath());

                if (!file.exists()) continue;

                try (FileInputStream fis = new FileInputStream(file)) {

                    ZipEntry zipEntry =
                            new ZipEntry(
                                    submission.getStudent().getEmail()
                                            + "_" + file.getName()
                            );

                    zos.putNextEntry(zipEntry);

                    byte[] buffer = new byte[1024];
                    int length;

                    while ((length = fis.read(buffer)) >= 0) {
                        zos.write(buffer, 0, length);
                    }

                    zos.closeEntry();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return zipPath;
    }


    // ===============================
    // TEACHER VIEW SUBMISSIONS
    // ===============================
    public List<SubmissionResponse> getSubmissionsByAssignmentDto(
            Long assignmentId
    ) {
        return submissionRepository.findByAssignmentId(assignmentId)
                .stream()
                .map(s -> new SubmissionResponse(
                        s.getId(),
                        s.getStudent().getName(),
                        s.getStudent().getEmail(),
                        s.getFilePath(),
                        s.getCodeLink(),
                        s.getMarks(),
                        s.getRemarks()
                ))
                .toList();
    }

    // ===============================
    // TEACHER EVALUATE SUBMISSION
    // ===============================
    public String evaluateSubmission(
            Long submissionId,
            Integer marks,
            String remarks
    ) {
        Submission submission =
                submissionRepository.findById(submissionId).orElse(null);

        if (submission == null) {
            return "Submission not found";
        }

        submission.setMarks(marks);
        submission.setRemarks(remarks);

        submissionRepository.save(submission);

        return "Submission evaluated successfully";
    }

    // ===============================
    // STUDENT VIEW OWN MARKS
    // ===============================
    public SubmissionResponse getStudentMarksDto(
            String studentEmail,
            Long assignmentId
    ) {
        Submission submission =
                submissionRepository
                        .findByStudentEmailAndAssignmentId(
                                studentEmail,
                                assignmentId
                        )
                        .orElse(null);

        if (submission == null) {
            return null;
        }

        return new SubmissionResponse(
                submission.getId(),
                submission.getStudent().getName(),
                submission.getStudent().getEmail(),
                submission.getFilePath(),
                submission.getCodeLink(),
                submission.getMarks(),
                submission.getRemarks()
        );
    }
}
