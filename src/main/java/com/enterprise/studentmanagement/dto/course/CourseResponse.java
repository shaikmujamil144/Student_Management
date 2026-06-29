package com.enterprise.studentmanagement.dto.course;

public record CourseResponse(
        Long id,
        String code,
        String title,
        Integer credits,
        String description,
        Long departmentId,
        String departmentName,
        Long facultyId,
        String facultyName,
        boolean active) {
}
