package org.example.studentassignment.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;

import org.example.studentassignment.model.User;
import org.example.studentassignment.payload.request.LoginRequest;
import org.example.studentassignment.payload.request.RegisterRequest;
import org.example.studentassignment.payload.response.AuthResponse;
import org.example.studentassignment.repository.UserRepository;
import org.example.studentassignment.security.JwtService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${google.client.id}")
    private String googleClientId;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // =========================
    // REGISTER
    // =========================
    public String register(RegisterRequest request) {

        String email = request.getEmail();

        // PCCOE email restriction
        if (!email.endsWith("@pccoepune.org")) {
            throw new RuntimeException("Only PCCOE email allowed");
        }

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        user.setYear(request.getYear());
        user.setSemester(request.getSemester());
        user.setBranch("AIML");

        user.setProfileComplete(true); // because manual signup already gives details

        userRepository.save(user);

        return "User registered successfully";
    }

    // =========================
    // NORMAL LOGIN
    // =========================
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole());

        return new AuthResponse(
                true,
                "Login successful",
                user.getId(),
                user.getRole(),
                token,
                user.getYear(),
                user.getProfileComplete()
        );
    }

    // =========================
    // GOOGLE LOGIN
    // =========================
    public AuthResponse googleLogin(String token) throws Exception {

        GoogleIdTokenVerifier verifier =
                new GoogleIdTokenVerifier.Builder(
                        new NetHttpTransport(),
                        new GsonFactory()
                )
                        .setAudience(Collections.singletonList(googleClientId))
                        .build();

        GoogleIdToken idToken = verifier.verify(token);

        if (idToken == null) {
            throw new RuntimeException("Invalid Google token");
        }

        GoogleIdToken.Payload payload = idToken.getPayload();

        String email = payload.getEmail();
        String name = (String) payload.get("name");

        // PCCOE restriction
        if (!email.endsWith("@pccoepune.org")) {
            throw new RuntimeException("Only PCCOE students allowed");
        }

        User user = userRepository.findByEmail(email).orElse(null);

        // Auto create user
        if (user == null) {

            user = new User();

            user.setEmail(email);
            user.setName(name);
            user.setPassword("GOOGLE_LOGIN");
            user.setRole("ROLE_STUDENT");

            user.setProfileComplete(false);

            userRepository.save(user);
        }

        String jwt = jwtService.generateToken(user.getEmail(), user.getRole());

        return new AuthResponse(
                true,
                "Google login successful",
                user.getId(),
                user.getRole(),
                jwt,
                user.getYear(),
                user.getProfileComplete()
        );
    }
}