package org.example.studentassignment.repository;

import org.example.studentassignment.model.Assignment;
import org.example.studentassignment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByTeacher(User teacher);

    List<Assignment> findByYearAndSemester(Integer year, Integer semester);

    List<Assignment> findByYearAndSemesterAndSubject(
            Integer year,
            Integer semester,
            String subject
    );

    @Query("""
        select distinct a.subject
        from Assignment a
        where a.year = :year and a.semester = :semester
    """)
    List<String> findDistinctSubjectsByYearAndSemester(
            Integer year,
            Integer semester
    );
}