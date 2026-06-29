package com.enterprise.studentmanagement.dto.marks;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record MarkRequest(
        @NotBlank String assessmentName,
        @NotNull @PositiveOrZero BigDecimal maxMarks,
        @NotNull @PositiveOrZero BigDecimal obtainedMarks,
        @NotNull Long studentId,
        @NotNull Long courseId,
        Long facultyId) {
}
