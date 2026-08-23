package com.shalini.faculty_student_placement_portal_api.service;

import com.shalini.faculty_student_placement_portal_api.entity.Student;
import com.shalini.faculty_student_placement_portal_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Student createStudent(Student student) {

        student.setId(idGenerator.getAndIncrement());
        students.add(student);

        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudent(Long id) {

        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with id: " + id
                        )
                );
    }

    public List<Student> getEligibleStudents(Double gpa) {

        return students.stream()
                .filter(student -> student.getGpa() >= gpa)
                .toList();
    }
}