package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.Faculty;
import com.enterprise.studentmanagement.dto.faculty.FacultyResponse;

public final class FacultyMapper {

    private FacultyMapper() {
    }

    public static FacultyResponse toResponse(Faculty faculty) {
        return new FacultyResponse(
                faculty.getId(),
                faculty.getEmployeeId(),
                faculty.getFirstName(),
                faculty.getLastName(),
                faculty.getEmail(),
                faculty.getPhone(),
                faculty.getDesignation(),
                faculty.getDepartment() != null ? faculty.getDepartment().getId() : null,
                faculty.getDepartment() != null ? faculty.getDepartment().getName() : null);
    }
}
