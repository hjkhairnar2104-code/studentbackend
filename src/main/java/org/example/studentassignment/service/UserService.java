package org.example.studentassignment.service;

import org.example.studentassignment.model.User;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // =========================
    // AUTO UPDATE YEAR & SEMESTER
    // =========================
    public void autoUpdateYearAndSemester(User student) {

        // Safety checks
        if (student.getAcademicStartDate() == null ||
                student.getYear() == null ||
                student.getSemester() == null) {
            return;
        }

        LocalDate startDate = student.getAcademicStartDate();
        LocalDate today = LocalDate.now();

        long monthsPassed =
                ChronoUnit.MONTHS.between(startDate, today);

        // Every 6 months → next semester
        int calculatedSemester = (int) (monthsPassed / 6) + 1;

        // Every 2 semesters → next year
        int calculatedYear = ((calculatedSemester - 1) / 2) + 1;

        // Cap values (Engineering assumption)
        if (calculatedYear > 4) {
            calculatedYear = 4;
            calculatedSemester = 2;
        }

        boolean updated = false;

        if (student.getSemester() == null || student.getSemester() != calculatedSemester) {
            student.setSemester(calculatedSemester);
            updated = true;
        }

        if (student.getYear() == null || student.getYear() != calculatedYear) {
            student.setYear(calculatedYear);
            updated = true;
        }

        if (updated) {
            userRepository.save(student);
        }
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
}