package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.MarkRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkRepository extends JpaRepository<MarkRecord, Long> {
    List<MarkRecord> findByStudent_Id(Long studentId);
    List<MarkRecord> findByCourse_Id(Long courseId);
}
