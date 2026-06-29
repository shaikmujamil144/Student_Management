package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.Student;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByRollNumber(String rollNumber);
    boolean existsByRollNumber(String rollNumber);
    boolean existsByEmail(String email);
    Page<Student> findByDepartment_Id(Long departmentId, Pageable pageable);
    List<Student> findByAttendancePercentageLessThanOrderByAttendancePercentageAsc(java.math.BigDecimal threshold);
    Page<Student> findByRollNumberContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String rollNumber, String firstName, String lastName, Pageable pageable);
}
