package org.example.studentassignment.service;

import org.example.studentassignment.model.Assignment;
import org.example.studentassignment.model.Submission;
import org.example.studentassignment.model.User;
import org.example.studentassignment.repository.AssignmentRepository;
import org.example.studentassignment.repository.SubmissionRepository;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;

    public AdminService(UserRepository userRepository,
                        AssignmentRepository assignmentRepository,
                        SubmissionRepository submissionRepository) {
        this.userRepository = userRepository;
        this.assignmentRepository = assignmentRepository;
        this.submissionRepository = submissionRepository;
    }

    // =========================
    // VIEW ALL USERS
    // =========================
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // =========================
    // VIEW USERS BY ROLE
    // =========================
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }

    // =========================
    // DELETE USER
    // =========================
    public String deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            return "User not found";
        }
        userRepository.deleteById(userId);
        return "User deleted successfully";
    }

    // =========================
    // VIEW ALL ASSIGNMENTS
    // =========================
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    // =========================
    // VIEW ALL SUBMISSIONS
    // =========================
    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }
}
