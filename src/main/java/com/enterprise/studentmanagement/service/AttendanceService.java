package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.attendance.AttendanceRequest;
import com.enterprise.studentmanagement.dto.attendance.AttendanceResponse;
import java.util.List;

public interface AttendanceService {
    AttendanceResponse mark(AttendanceRequest request);
    AttendanceResponse update(Long id, AttendanceRequest request);
    List<AttendanceResponse> getByStudent(Long studentId);
}
