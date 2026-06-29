package com.enterprise.studentmanagement.dto.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CourseRequest(
        @NotBlank @Size(max = 30) String code,
        @NotBlank @Size(max = 150) String title,
        @NotNull @Positive Integer credits,
        @Size(max = 500) String description,
        @NotNull Long departmentId,
        Long facultyId,
        Boolean active) {
}
