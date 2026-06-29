package com.enterprise.studentmanagement.controller.rest.report;

import com.enterprise.studentmanagement.service.report.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping(value = "/students.csv", produces = "text/csv")
    public ResponseEntity<byte[]> studentsCsv() {
        return file("students-report.csv", reportService.exportStudentsCsv());
    }

    @GetMapping(value = "/attendance.csv", produces = "text/csv")
    public ResponseEntity<byte[]> attendanceCsv() {
        return file("attendance-report.csv", reportService.exportAttendanceCsv());
    }

    @GetMapping(value = "/marks.csv", produces = "text/csv")
    public ResponseEntity<byte[]> marksCsv() {
        return file("marks-report.csv", reportService.exportMarksCsv());
    }

    @GetMapping(value = "/fees.csv", produces = "text/csv")
    public ResponseEntity<byte[]> feesCsv() {
        return file("fees-report.csv", reportService.exportFeesCsv());
    }

    @GetMapping(value = "/departments.csv", produces = "text/csv")
    public ResponseEntity<byte[]> departmentsCsv() {
        return file("departments-report.csv", reportService.exportDepartmentsCsv());
    }

    private ResponseEntity<byte[]> file(String fileName, byte[] content) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(content);
    }
}
