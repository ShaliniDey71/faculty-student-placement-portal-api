package com.shalini.faculty_student_placement_portal_api.service;

import com.shalini.faculty_student_placement_portal_api.entity.Company;
import com.shalini.faculty_student_placement_portal_api.entity.JobPosting;
import com.shalini.faculty_student_placement_portal_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class JobPostingService {

    private final List<JobPosting> jobs = new ArrayList<>();
    private final CompanyService companyService;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public JobPostingService(CompanyService companyService) {
        this.companyService = companyService;
    }

    public JobPosting createJob(Long companyId, JobPosting jobPosting) {

        Company company = companyService.getCompany(companyId);

        jobPosting.setId(idGenerator.getAndIncrement());
        jobPosting.setCompanyId(company.getId());

        jobs.add(jobPosting);

        return jobPosting;
    }

    public List<JobPosting> getAllJobs() {
        return jobs;
    }

    public JobPosting getJob(Long id) {

        return jobs.stream()
                .filter(job -> job.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job posting not found with id: " + id
                        )
                );
    }

    public List<JobPosting> getEligibleJobs(Double gpa) {

        return jobs.stream()
                .filter(job -> job.getMinimumGpa() <= gpa)
                .toList();
    }

    public List<JobPosting> getCompanyJobs(Long companyId) {

        companyService.getCompany(companyId);

        return jobs.stream()
                .filter(job -> job.getCompanyId().equals(companyId))
                .toList();
    }
}