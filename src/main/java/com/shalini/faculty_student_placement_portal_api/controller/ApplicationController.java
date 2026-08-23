package com.shalini.faculty_student_placement_portal_api.controller;

import com.shalini.faculty_student_placement_portal_api.dto.ApplicationRequest;
import com.shalini.faculty_student_placement_portal_api.entity.Application;
import com.shalini.faculty_student_placement_portal_api.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<Application> apply(
            @Valid @RequestBody ApplicationRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        applicationService.apply(
                                request.getStudentId(),
                                request.getJobId()
                        )
                );
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Application>> getStudentApplications(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                applicationService.getStudentApplications(studentId)
        );
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getJobApplications(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                applicationService.getJobApplications(jobId)
        );
    }
}