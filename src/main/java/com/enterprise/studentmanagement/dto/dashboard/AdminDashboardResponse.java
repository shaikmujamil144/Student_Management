package com.enterprise.studentmanagement.dto.dashboard;

import java.math.BigDecimal;
import java.util.List;

public record AdminDashboardResponse(
        long totalStudents,
        long totalFaculty,
        long totalDepartments,
        long totalCourses,
        BigDecimal averageAttendance,
        BigDecimal feeCollection,
        BigDecimal dueAmount,
        List<String> lowAttendanceStudents,
        List<String> topPerformers) {
}