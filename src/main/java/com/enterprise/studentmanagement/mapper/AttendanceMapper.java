package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.AttendanceRecord;
import com.enterprise.studentmanagement.dto.attendance.AttendanceResponse;

public final class AttendanceMapper {

    private AttendanceMapper() {
    }

    public static AttendanceResponse toResponse(AttendanceRecord record) {
        return new AttendanceResponse(
                record.getId(),
                record.getAttendanceDate(),
                record.getStatus(),
                record.getRemarks(),
                record.getStudent() != null ? record.getStudent().getId() : null,
                record.getStudent() != null ? record.getStudent().getFirstName() + " " + record.getStudent().getLastName() : null,
                record.getCourse() != null ? record.getCourse().getId() : null,
                record.getCourse() != null ? record.getCourse().getTitle() : null,
                record.getMarkedBy() != null ? record.getMarkedBy().getId() : null,
                record.getMarkedBy() != null ? record.getMarkedBy().getFirstName() + " " + record.getMarkedBy().getLastName() : null);
    }
}
