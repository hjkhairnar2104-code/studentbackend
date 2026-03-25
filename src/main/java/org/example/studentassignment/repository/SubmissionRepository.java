package org.example.studentassignment.repository;



import org.example.studentassignment.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    // all submissions of one assignment
    List<Submission> findByAssignmentId(Long assignmentId);

    // check if student already submitted
    Submission findByAssignmentIdAndStudentId(Long assignmentId, Long studentId);


    Optional<Submission> findByStudentEmailAndAssignmentId(
            String studentEmail,
            Long assignmentId
    );
}
