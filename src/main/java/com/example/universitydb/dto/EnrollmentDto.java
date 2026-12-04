package com.example.universitydb.dto;

public record EnrollmentDto(
        Long id,
        String studentCode,
        String studentName,
        String courseCode,
        String courseTitle,
        String grade) {
}
