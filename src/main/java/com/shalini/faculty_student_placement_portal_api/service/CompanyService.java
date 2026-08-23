package com.shalini.faculty_student_placement_portal_api.service;

import com.shalini.faculty_student_placement_portal_api.entity.Company;
import com.shalini.faculty_student_placement_portal_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CompanyService {

    private final List<Company> companies = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Company createCompany(Company company) {

        company.setId(idGenerator.getAndIncrement());
        companies.add(company);

        return company;
    }

    public List<Company> getAllCompanies() {
        return companies;
    }

    public Company getCompany(Long id) {

        return companies.stream()
                .filter(company -> company.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Company not found with id: " + id
                        )
                );
    }
}