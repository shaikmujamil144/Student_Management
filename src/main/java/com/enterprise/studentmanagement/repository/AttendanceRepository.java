package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.AttendanceRecord;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByStudent_Id(Long studentId);
    List<AttendanceRecord> findByAttendanceDateBetween(LocalDate startDate, LocalDate endDate);
    long countByStudent_IdAndStatus(Long studentId, com.enterprise.studentmanagement.domain.enums.AttendanceStatus status);
    List<AttendanceRecord> findByStudent_AttendancePercentageLessThan(BigDecimal threshold);
}
