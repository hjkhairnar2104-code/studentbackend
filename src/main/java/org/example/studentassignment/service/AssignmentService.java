package org.example.studentassignment.service;

import org.example.studentassignment.model.Assignment;
import org.example.studentassignment.model.User;
import org.example.studentassignment.payload.response.AssignmentResponse;
import org.example.studentassignment.repository.AssignmentRepository;
import org.example.studentassignment.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;
    private final AcademicProgressService academicProgressService;

    public AssignmentService(
            AssignmentRepository assignmentRepository,
            UserRepository userRepository,
            FileStorageService fileStorageService,
            AcademicProgressService academicProgressService
    ) {
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
        this.academicProgressService = academicProgressService;
    }

    public void deleteAssignment(Long assignmentId, String teacherEmail) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        if (!assignment.getTeacher().getEmail().equals(teacherEmail)) {
            throw new RuntimeException("Unauthorized delete attempt");
        }

        assignmentRepository.delete(assignment);
    }

    // ===============================
// GET ASSIGNMENT PDF PATH
// ===============================
    public String getAssignmentPdfPath(Long assignmentId) {

        Assignment assignment =
                assignmentRepository.findById(assignmentId).orElse(null);

        if (assignment == null) {
            return null;
        }

        return assignment.getAssignmentPdfPath();
    }

    // ===============================
    // CREATE ASSIGNMENT (NO PDF)
    // ===============================
    public String createAssignment(
            String teacherEmail,
            String title,
            String description,
            Integer year,
            Integer semester,
            String subject,
            LocalDate deadline
    ) {
        User teacher = userRepository.findByEmail(teacherEmail).orElse(null);

        if (teacher == null || !"ROLE_TEACHER".equals(teacher.getRole())) {
            return "Only teachers can create assignments";
        }

        Assignment assignment = new Assignment();
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setYear(year);
        assignment.setSemester(semester);
        assignment.setSubject(subject);
        assignment.setDeadline(deadline);
        assignment.setTeacher(teacher);
        assignment.setTeacherName(teacher.getName());
        assignment.setCodeVisible(false);

        assignmentRepository.save(assignment);
        return "Assignment created successfully";
    }

    // ===============================
    // CREATE ASSIGNMENT WITH PDF
    // ===============================
    public String createAssignmentWithPdf(
            String teacherEmail,
            String title,
            String description,
            Integer year,
            Integer semester,
            String subject,
            LocalDate deadline,
            MultipartFile pdf
    ) {
        User teacher = userRepository.findByEmail(teacherEmail).orElse(null);

        if (teacher == null || !"ROLE_TEACHER".equals(teacher.getRole())) {
            return "Only teachers can create assignments";
        }

        String pdfPath = fileStorageService.saveAssignmentPdf(pdf);
        if (pdfPath == null) {
            return "PDF upload failed";
        }

        Assignment assignment = new Assignment();
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setYear(year);
        assignment.setSemester(semester);
        assignment.setSubject(subject);
        assignment.setDeadline(deadline);
        assignment.setTeacher(teacher);
        assignment.setTeacherName(teacher.getName());
        assignment.setAssignmentPdfPath(pdfPath);
        assignment.setCodeVisible(false);

        assignmentRepository.save(assignment);
        return "Assignment created with PDF";
    }

    // ===============================
    // TEACHER VIEW OWN ASSIGNMENTS
    // ===============================
    public List<AssignmentResponse> getAssignmentsForTeacher(String email) {

        User teacher = userRepository.findByEmail(email).orElse(null);
        if (teacher == null) return List.of();

        return assignmentRepository.findByTeacher(teacher)
                .stream()
                .map(this::toDto)
                .toList();
    }

    // ===============================
    // STUDENT – SUBJECT LIST
    // ===============================
    public List<String> getSubjectsForLoggedStudent(String email) {

        User student = userRepository.findByEmail(email).orElse(null);
        if (student == null) return List.of();

        academicProgressService.updateIfRequired(student);

        return assignmentRepository.findDistinctSubjectsByYearAndSemester(
                student.getYear(),
                student.getSemester()
        );
    }

    // ===============================
    // STUDENT – ASSIGNMENTS BY SUBJECT
    // ===============================
    public List<AssignmentResponse> getAssignmentsForStudentBySubject(
            String email,
            String subject
    ) {
        User student = userRepository.findByEmail(email).orElse(null);
        if (student == null) return List.of();

        academicProgressService.updateIfRequired(student);

        return assignmentRepository
                .findByYearAndSemesterAndSubject(
                        student.getYear(),
                        student.getSemester(),
                        subject
                )
                .stream()
                .map(this::toDto)
                .toList();
    }

    // ===============================
    // UNLOCK CODE
    // ===============================
    public String unlockCode(Long assignmentId) {
        Assignment assignment =
                assignmentRepository.findById(assignmentId).orElse(null);

        if (assignment == null) return "Assignment not found";

        assignment.setCodeVisible(true);
        assignmentRepository.save(assignment);
        return "Code unlocked";
    }

    public boolean isCodeVisible(Long assignmentId) {
        Assignment assignment =
                assignmentRepository.findById(assignmentId).orElse(null);
        return assignment != null && assignment.isCodeVisible();
    }

    // ===============================
    // DTO MAPPER
    // ===============================
    private AssignmentResponse toDto(Assignment a) {
        return new AssignmentResponse(
                a.getId(),
                a.getTitle(),
                a.getDescription(),
                a.getYear(),
                a.getSemester(),
                a.getSubject(),
                a.getDeadline().toString(),
                a.getTeacherName(),
                a.isCodeVisible(),
                a.getAssignmentPdfPath() != null,
                a.getAssignmentPdfPath() != null
                        ? "/file/assignment-pdf/" + a.getId()
                        : null
        );
    }
}