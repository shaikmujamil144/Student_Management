package com.enterprise.studentmanagement.service.report;

import com.enterprise.studentmanagement.repository.AttendanceRepository;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.repository.FeeRepository;
import com.enterprise.studentmanagement.repository.MarkRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final StudentRepository studentRepository;
    private final AttendanceRepository attendanceRepository;
    private final MarkRepository markRepository;
    private final FeeRepository feeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public byte[] exportStudentsCsv() {
        StringBuilder csv = new StringBuilder("Roll Number,Name,Email,Department,Semester,Attendance,CGPA,Fee Status\n");
        studentRepository.findAll().forEach(student -> csv.append(quote(student.getRollNumber())).append(',')
                .append(quote(student.getFirstName() + " " + student.getLastName())).append(',')
                .append(quote(student.getEmail())).append(',')
                .append(quote(student.getDepartment() != null ? student.getDepartment().getName() : "")).append(',')
                .append(student.getSemester() == null ? "" : student.getSemester()).append(',')
                .append(student.getAttendancePercentage() == null ? "" : student.getAttendancePercentage()).append(',')
                .append(student.getCgpa() == null ? "" : student.getCgpa()).append(',')
                .append(student.getDueFee() != null && student.getDueFee().signum() > 0 ? "DUE" : "PAID")
                .append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] exportAttendanceCsv() {
        StringBuilder csv = new StringBuilder("Date,Student,Course,Status,Remarks\n");
        attendanceRepository.findAll().forEach(record -> csv.append(quote(String.valueOf(record.getAttendanceDate()))).append(',')
                .append(quote(record.getStudent() != null ? record.getStudent().getRollNumber() + " - " + record.getStudent().getFirstName() + " " + record.getStudent().getLastName() : "")).append(',')
                .append(quote(record.getCourse() != null ? record.getCourse().getTitle() : "")).append(',')
                .append(quote(String.valueOf(record.getStatus()))).append(',')
                .append(quote(record.getRemarks())).append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] exportMarksCsv() {
        StringBuilder csv = new StringBuilder("Assessment,Student,Course,Max,Obtained,Average,Grade,Result\n");
        markRepository.findAll().forEach(record -> csv.append(quote(record.getAssessmentName())).append(',')
                .append(quote(record.getStudent() != null ? record.getStudent().getRollNumber() + " - " + record.getStudent().getFirstName() + " " + record.getStudent().getLastName() : "")).append(',')
                .append(quote(record.getCourse() != null ? record.getCourse().getTitle() : "")).append(',')
                .append(record.getMaxMarks() == null ? "" : record.getMaxMarks()).append(',')
                .append(record.getObtainedMarks() == null ? "" : record.getObtainedMarks()).append(',')
                .append(record.getAverageMarks() == null ? "" : record.getAverageMarks()).append(',')
                .append(quote(String.valueOf(record.getGrade()))).append(',')
                .append(record.isPassResult() ? "PASS" : "FAIL")
                .append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] exportFeesCsv() {
        StringBuilder csv = new StringBuilder("Date,Student,Amount,Mode,Reference,Status,Due\n");
        feeRepository.findAll().forEach(record -> csv.append(quote(String.valueOf(record.getPaymentDate()))).append(',')
                .append(quote(record.getStudent() != null ? record.getStudent().getRollNumber() + " - " + record.getStudent().getFirstName() + " " + record.getStudent().getLastName() : "")).append(',')
                .append(record.getAmount() == null ? "" : record.getAmount()).append(',')
                .append(quote(record.getMode())).append(',')
                .append(quote(record.getReferenceNumber())).append(',')
                .append(quote(String.valueOf(record.getFeeStatus()))).append(',')
                .append(record.getDueFee() == null ? "" : record.getDueFee())
                .append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] exportDepartmentsCsv() {
        StringBuilder csv = new StringBuilder("Code,Name,Description\n");
        departmentRepository.findAll().forEach(department -> csv.append(quote(department.getCode())).append(',')
                .append(quote(department.getName())).append(',')
                .append(quote(department.getDescription())).append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String quote(String value) {
        if (value == null) {
            return "";
        }
        return '"' + value.replace("\"", "\"\"") + '"';
    }
}
