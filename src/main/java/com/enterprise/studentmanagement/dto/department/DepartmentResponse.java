package com.enterprise.studentmanagement.dto.department;

public record DepartmentResponse(
        Long id,
        String code,
        String name,
        String description) {
}
