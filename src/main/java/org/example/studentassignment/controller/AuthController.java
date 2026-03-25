package org.example.studentassignment.controller;

import org.example.studentassignment.payload.request.LoginRequest;
import org.example.studentassignment.payload.request.RegisterRequest;
import org.example.studentassignment.payload.response.ApiResponse;
import org.example.studentassignment.payload.response.AuthResponse;
import org.example.studentassignment.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse register(@RequestBody RegisterRequest request) {
        return new ApiResponse(
                true,
                authService.register(request)
        );
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    // GOOGLE LOGIN
    @PostMapping("/google")
    public AuthResponse googleLogin(@RequestBody Map<String, String> request) throws Exception {

        String token = request.get("token");

        return authService.googleLogin(token);
    }
}