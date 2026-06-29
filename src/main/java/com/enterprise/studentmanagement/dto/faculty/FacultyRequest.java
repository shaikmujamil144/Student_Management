package com.enterprise.studentmanagement.dto.faculty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record FacultyRequest(
        @NotBlank @Size(max = 40) String employeeId,
        @NotBlank @Size(max = 80) String firstName,
        @NotBlank @Size(max = 80) String lastName,
        @NotBlank @Email @Size(max = 120) String email,
        @Size(max = 20) String phone,
        @Size(max = 100) String designation,
        @NotNull Long departmentId) {
}
