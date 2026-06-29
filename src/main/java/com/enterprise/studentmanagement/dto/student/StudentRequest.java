package com.enterprise.studentmanagement.dto.student;

import com.enterprise.studentmanagement.domain.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record StudentRequest(
        @NotBlank @Size(max = 40) String rollNumber,
        @NotBlank @Size(max = 80) String firstName,
        @NotBlank @Size(max = 80) String lastName,
        @NotBlank @Email @Size(max = 120) String email,
        @Size(max = 20) String phone,
        @Size(max = 500) String address,
        @NotNull Gender gender,
        @NotNull Integer semester,
        LocalDate admissionDate,
        @Size(max = 255) String photoUrl,
        @PositiveOrZero BigDecimal cgpa,
        @PositiveOrZero BigDecimal attendancePercentage,
        BigDecimal totalFee,
        BigDecimal paidFee,
        BigDecimal dueFee,
        @NotNull Long departmentId) {
}