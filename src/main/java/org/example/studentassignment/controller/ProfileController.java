package org.example.studentassignment.controller;

import org.example.studentassignment.model.User;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ===============================
    // COMPLETE PROFILE
    // ===============================
    @PutMapping("/complete")
    public String completeProfile(@RequestBody Map<String,Object> data){

        // GET LOGGED USER FROM JWT
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String role = user.getRole();

        // ===============================
        // STUDENT PROFILE
        // ===============================
        if(role.equals("ROLE_STUDENT")){

            user.setYear(Integer.parseInt(data.get("year").toString()));
            user.setSemester(Integer.parseInt(data.get("semester").toString()));
            user.setBranch("AIML");

        }

        // ===============================
        // TEACHER PROFILE
        // ===============================
        if(role.equals("ROLE_TEACHER")){

            user.setTeacherSubject(data.get("subject").toString());

            if(data.get("profileLink") != null){
                user.setProfileLink(data.get("profileLink").toString());
            }

        }

        user.setProfileComplete(true);

        userRepository.save(user);

        return "Profile completed";
    }
}