package org.example.studentassignment.service;

import org.example.studentassignment.model.User;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class AcademicProgressService {

    private final UserRepository userRepository;

    public AcademicProgressService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void updateIfRequired(User student) {

        if (student.getAcademicStartDate() == null ||
                student.getYear() == null ||
                student.getSemester() == null) {
            return;
        }

        long monthsPassed = ChronoUnit.MONTHS.between(
                student.getAcademicStartDate(),
                LocalDate.now()
        );

        // Every 6 months → next semester
        int semestersPassed = (int) (monthsPassed / 6);

        // 🔥 START FROM REGISTERED STATE
        int baseYear = student.getYear();
        int baseSemester = student.getSemester();

        int newSemester = baseSemester + semestersPassed;
        int newYear = baseYear;

        // Handle semester overflow
        while (newSemester > 2) {
            newSemester -= 2;
            newYear++;
        }

        // Cap final year
        if (newYear > 4) {
            newYear = 4;
            newSemester = 2;
        }

        boolean updated = false;

        if (!student.getYear().equals(newYear)) {
            student.setYear(newYear);
            updated = true;
        }

        if (!student.getSemester().equals(newSemester)) {
            student.setSemester(newSemester);
            updated = true;
        }

        if (updated) {
            userRepository.save(student);
        }
    }
}

    /**
     * Automatically updates year & semester
     * based on academicStartDate
     */
