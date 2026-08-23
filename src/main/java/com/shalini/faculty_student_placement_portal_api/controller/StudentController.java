package com.shalini.faculty_student_placement_portal_api.controller;

import com.shalini.faculty_student_placement_portal_api.entity.Student;
import com.shalini.faculty_student_placement_portal_api.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody Student student) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createStudent(student));
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudent(id));
    }

    @GetMapping("/eligible")
    public ResponseEntity<List<Student>> getEligibleStudents(
            @RequestParam Double gpa) {

        return ResponseEntity.ok(
                studentService.getEligibleStudents(gpa)
        );
    }
}