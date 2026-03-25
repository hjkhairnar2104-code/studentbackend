package org.example.studentassignment.controller;

import org.example.studentassignment.model.User;
import org.example.studentassignment.payload.response.ApiResponse;
import org.example.studentassignment.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // =========================
    // VIEW ALL USERS
    // =========================
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // =========================
    // VIEW USERS BY ROLE
    // =========================
    @GetMapping("/role/{role}")
    public List<User> getUsersByRole(@PathVariable String role) {
        return userService.getUsersByRole(role);
    }

    // =========================
    // DELETE USER (ADMIN ONLY)
    // =========================
    @DeleteMapping("/{userId}")
    public ApiResponse deleteUser(@PathVariable Long userId) {

        return new ApiResponse(
                true,
                userService.deleteUser(userId)
        );
    }
}
