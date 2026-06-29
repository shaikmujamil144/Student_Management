package com.enterprise.studentmanagement.dto.attendance;

import com.enterprise.studentmanagement.domain.enums.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record AttendanceRequest(
        @NotNull LocalDate attendanceDate,
        @NotNull AttendanceStatus status,
        String remarks,
        @NotNull Long studentId,
        @NotNull Long courseId,
        Long markedById) {
}
