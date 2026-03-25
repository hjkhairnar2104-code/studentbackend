package org.example.studentassignment.controller;

import org.example.studentassignment.model.Assignment;
import org.example.studentassignment.model.Submission;
import org.example.studentassignment.model.User;
import org.example.studentassignment.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // =========================
    // VIEW ALL USERS
    // =========================
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return adminService.getAllUsers();
    }

    // =========================
    // VIEW USERS BY ROLE
    // =========================
    @GetMapping("/users/{role}")
    public List<User> getUsersByRole(@PathVariable String role) {
        return adminService.getUsersByRole(role);
    }

    // =========================
    // DELETE USER
    // =========================
    @DeleteMapping("/user/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        return adminService.deleteUser(userId);
    }

    // =========================
    // VIEW ALL ASSIGNMENTS
    // =========================
    @GetMapping("/assignments")
    public List<Assignment> getAllAssignments() {
        return adminService.getAllAssignments();
    }

    // =========================
    // VIEW ALL SUBMISSIONS
    // =========================
    @GetMapping("/submissions")
    public List<Submission> getAllSubmissions() {
        return adminService.getAllSubmissions();
    }
}
