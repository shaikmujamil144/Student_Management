package com.enterprise.studentmanagement.dto.student;

import com.enterprise.studentmanagement.domain.enums.Gender;
import java.math.BigDecimal;
import java.time.LocalDate;

public record StudentResponse(
        Long id,
        String rollNumber,
        String firstName,
        String lastName,
        String email,
        String phone,
        String address,
        Gender gender,
        Integer semester,
        LocalDate admissionDate,
        String photoUrl,
        BigDecimal cgpa,
        BigDecimal attendancePercentage,
        BigDecimal totalFee,
        BigDecimal paidFee,
        BigDecimal dueFee,
        Long departmentId,
        String departmentName) {
}