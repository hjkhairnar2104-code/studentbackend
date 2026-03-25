package org.example.studentassignment.service;

import org.example.studentassignment.model.Submission;
import org.example.studentassignment.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

@Service
public class EvaluationService {

    private final SubmissionRepository submissionRepository;
    private final NotificationService notificationService;

    public EvaluationService(SubmissionRepository submissionRepository,
                             NotificationService notificationService) {
        this.submissionRepository = submissionRepository;
        this.notificationService = notificationService;
    }

    // ===============================
    // TEACHER EVALUATE SUBMISSION
    // ===============================
    public String evaluateSubmission(Long submissionId,
                                     Integer marks,
                                     String remarks) {

        Submission submission =
                submissionRepository.findById(submissionId).orElse(null);

        if (submission == null) {
            return "Submission not found";
        }

        submission.setMarks(marks);
        submission.setRemarks(remarks);

        submissionRepository.save(submission);

        // 🔔 NOTIFY STUDENT
        notificationService.notifyUser(
                submission.getStudent(),
                "Your assignment has been evaluated. Marks: " + marks
        );

        return "Marks updated successfully";
    }
}
