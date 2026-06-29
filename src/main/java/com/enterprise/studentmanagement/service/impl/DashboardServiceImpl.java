package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.dto.dashboard.AdminDashboardResponse;
import com.enterprise.studentmanagement.repository.CourseRepository;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.repository.FeeRepository;
import com.enterprise.studentmanagement.repository.FacultyRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import com.enterprise.studentmanagement.service.DashboardService;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    private final FeeRepository feeRepository;

    @Override
    public AdminDashboardResponse getAdminDashboard() {
        long totalStudents = studentRepository.count();
        long totalFaculty = facultyRepository.count();
        long totalDepartments = departmentRepository.count();
        long totalCourses = courseRepository.count();
                BigDecimal attendanceTotal = BigDecimal.ZERO;
                for (var student : studentRepository.findAll()) {
                        if (student.getAttendancePercentage() != null) {
                                attendanceTotal = attendanceTotal.add(student.getAttendancePercentage());
                        }
                }
                BigDecimal averageAttendance = totalStudents == 0 ? BigDecimal.ZERO : attendanceTotal.divide(BigDecimal.valueOf(totalStudents), java.math.RoundingMode.HALF_UP);
                BigDecimal feeCollection = BigDecimal.ZERO;
                BigDecimal dueAmount = BigDecimal.ZERO;
                for (var transaction : feeRepository.findAll()) {
                        if (transaction.getAmount() != null) {
                                feeCollection = feeCollection.add(transaction.getAmount());
                        }
                        if (transaction.getDueFee() != null) {
                                dueAmount = dueAmount.add(transaction.getDueFee());
                        }
                }
        List<String> lowAttendanceStudents = studentRepository.findByAttendancePercentageLessThanOrderByAttendancePercentageAsc(new BigDecimal("75"))
                .stream()
                .map(student -> student.getRollNumber() + " - " + student.getFirstName() + " " + student.getLastName())
                .toList();
        List<String> topPerformers = studentRepository.findAll().stream()
                .sorted((left, right) -> {
                    BigDecimal leftCgpa = left.getCgpa() == null ? BigDecimal.ZERO : left.getCgpa();
                    BigDecimal rightCgpa = right.getCgpa() == null ? BigDecimal.ZERO : right.getCgpa();
                    return rightCgpa.compareTo(leftCgpa);
                })
                .limit(5)
                .map(student -> student.getRollNumber() + " - " + student.getFirstName() + " " + student.getLastName())
                .toList();
        return new AdminDashboardResponse(totalStudents, totalFaculty, totalDepartments, totalCourses, averageAttendance, feeCollection, dueAmount, lowAttendanceStudents, topPerformers);
    }
}
