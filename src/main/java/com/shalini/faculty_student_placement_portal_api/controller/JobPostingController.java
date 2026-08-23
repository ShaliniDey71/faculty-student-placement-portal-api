package com.shalini.faculty_student_placement_portal_api.controller;

import com.shalini.faculty_student_placement_portal_api.entity.JobPosting;
import com.shalini.faculty_student_placement_portal_api.service.JobPostingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobPostingController {

    private final JobPostingService jobPostingService;

    public JobPostingController(JobPostingService jobPostingService) {
        this.jobPostingService = jobPostingService;
    }

    @PostMapping("/company/{companyId}")
    public ResponseEntity<JobPosting> createJob(
            @PathVariable Long companyId,
            @Valid @RequestBody JobPosting jobPosting) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobPostingService.createJob(companyId, jobPosting));
    }

    @GetMapping
    public ResponseEntity<List<JobPosting>> getAllJobs() {
        return ResponseEntity.ok(jobPostingService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosting> getJob(
            @PathVariable Long id) {

        return ResponseEntity.ok(jobPostingService.getJob(id));
    }

    @GetMapping("/eligible")
    public ResponseEntity<List<JobPosting>> getEligibleJobs(
            @RequestParam Double gpa) {

        return ResponseEntity.ok(
                jobPostingService.getEligibleJobs(gpa)
        );
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<JobPosting>> getCompanyJobs(
            @PathVariable Long companyId) {

        return ResponseEntity.ok(
                jobPostingService.getCompanyJobs(companyId)
        );
    }
}