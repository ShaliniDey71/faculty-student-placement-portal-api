package com.shalini.faculty_student_placement_portal_api.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    private Long id;

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;
}