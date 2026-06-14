package pl.dmcs.university.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.dmcs.university.model.Subject;
import pl.dmcs.university.model.Grade;
import pl.dmcs.university.repository.SubjectRepository;
import pl.dmcs.university.repository.GradeRepository;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600)
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    SubjectRepository subjectRepository;

    @Autowired
    GradeRepository gradeRepository;

    @GetMapping("/subjects")
    @PreAuthorize("hasRole('STUDENT') or hasRole('ADMIN')")
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @GetMapping("/grades/{studentId}")
    @PreAuthorize("hasRole('STUDENT') or hasRole('ADMIN')")
    public List<Grade> getMyGrades(@PathVariable Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }
}