package com.enterprise.studentmanagement.dto.attendance;

import com.enterprise.studentmanagement.domain.enums.AttendanceStatus;
import java.time.LocalDate;

public record AttendanceResponse(
        Long id,
        LocalDate attendanceDate,
        AttendanceStatus status,
        String remarks,
        Long studentId,
        String studentName,
        Long courseId,
        String courseTitle,
        Long markedById,
        String markedByName) {
}
