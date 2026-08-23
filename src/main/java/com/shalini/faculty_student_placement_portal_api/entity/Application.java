package com.shalini.faculty_student_placement_portal_api.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    private Long id;

    private Long studentId;

    private Long jobId;

    private String status;
}