package com.example.universitydb.dto;

public record CourseDto(Long id, String code, String title, int credits, String lecturerName, String departmentName) {
}
