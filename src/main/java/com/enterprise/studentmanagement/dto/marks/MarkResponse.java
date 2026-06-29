package com.enterprise.studentmanagement.dto.marks;

import com.enterprise.studentmanagement.domain.enums.Grade;
import java.math.BigDecimal;

public record MarkResponse(
        Long id,
        String assessmentName,
        BigDecimal maxMarks,
        BigDecimal obtainedMarks,
        BigDecimal totalMarks,
        BigDecimal averageMarks,
        boolean passResult,
        Grade grade,
        Long studentId,
        String studentName,
        Long courseId,
        String courseTitle,
        Long facultyId,
        String facultyName) {
}
