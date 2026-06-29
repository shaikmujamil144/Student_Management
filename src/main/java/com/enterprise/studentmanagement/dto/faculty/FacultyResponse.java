package com.enterprise.studentmanagement.dto.faculty;

public record FacultyResponse(
        Long id,
        String employeeId,
        String firstName,
        String lastName,
        String email,
        String phone,
        String designation,
        Long departmentId,
        String departmentName) {
}
