package com.enterprise.studentmanagement.service.report;

public interface ReportService {
    byte[] exportStudentsCsv();
    byte[] exportAttendanceCsv();
    byte[] exportMarksCsv();
    byte[] exportFeesCsv();
    byte[] exportDepartmentsCsv();
}
