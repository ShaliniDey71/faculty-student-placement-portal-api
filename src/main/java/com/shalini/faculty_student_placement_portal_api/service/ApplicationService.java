package com.shalini.faculty_student_placement_portal_api.service;

import com.shalini.faculty_student_placement_portal_api.entity.Application;
import com.shalini.faculty_student_placement_portal_api.entity.JobPosting;
import com.shalini.faculty_student_placement_portal_api.entity.Student;
import com.shalini.faculty_student_placement_portal_api.exception.InvalidApplicationException;
import com.shalini.faculty_student_placement_portal_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ApplicationService {

    private final List<Application> applications = new ArrayList<>();

    private final StudentService studentService;
    private final JobPostingService jobPostingService;

    private final AtomicLong idGenerator = new AtomicLong(1);

    public ApplicationService(
            StudentService studentService,
            JobPostingService jobPostingService) {

        this.studentService = studentService;
        this.jobPostingService = jobPostingService;
    }

    public Application apply(Long studentId, Long jobId) {

        Student student = studentService.getStudent(studentId);

        JobPosting job = jobPostingService.getJob(jobId);

        if (student.getGpa() < job.getMinimumGpa()) {

            throw new InvalidApplicationException(
                    "Student does not meet the minimum GPA requirement of "
                            + job.getMinimumGpa()
            );
        }

        boolean hasRequiredSkill = student.getSkills()
                .stream()
                .anyMatch(skill ->
                        skill.equalsIgnoreCase(job.getRequiredSkill())
                );

        if (!hasRequiredSkill) {

            throw new InvalidApplicationException(
                    "Student does not have the required skill: "
                            + job.getRequiredSkill()
            );
        }

        boolean alreadyApplied = applications.stream()
                .anyMatch(application ->
                        application.getStudentId().equals(studentId)
                                && application.getJobId().equals(jobId)
                );

        if (alreadyApplied) {

            throw new InvalidApplicationException(
                    "Student has already applied for this job"
            );
        }

        Application application = new Application();

        application.setId(idGenerator.getAndIncrement());
        application.setStudentId(studentId);
        application.setJobId(jobId);
        application.setStatus("APPLIED");

        applications.add(application);

        return application;
    }

    public List<Application> getStudentApplications(Long studentId) {

        studentService.getStudent(studentId);

        return applications.stream()
                .filter(application ->
                        application.getStudentId().equals(studentId))
                .toList();
    }

    public List<Application> getJobApplications(Long jobId) {

        jobPostingService.getJob(jobId);

        return applications.stream()
                .filter(application ->
                        application.getJobId().equals(jobId))
                .toList();
    }
}