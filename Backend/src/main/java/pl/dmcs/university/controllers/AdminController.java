package pl.dmcs.university.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.dmcs.university.model.Subject;
import pl.dmcs.university.model.Grade;
import pl.dmcs.university.repository.SubjectRepository;
import pl.dmcs.university.repository.GradeRepository;

@RestController
@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600)
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    SubjectRepository subjectRepository;

    @Autowired
    GradeRepository gradeRepository;

    @PostMapping("/subjects")
    @PreAuthorize("hasRole('ADMIN')")
    public Subject addSubject(@RequestBody Subject subject) {
        return subjectRepository.save(subject);
    }

    @PostMapping("/grades")
    @PreAuthorize("hasRole('ADMIN')")
    public Grade assignGrade(@RequestBody Grade grade) {
        return gradeRepository.save(grade);
    }
}