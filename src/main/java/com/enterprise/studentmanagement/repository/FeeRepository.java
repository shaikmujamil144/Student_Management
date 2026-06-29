package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.FeeTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeRepository extends JpaRepository<FeeTransaction, Long> {
    List<FeeTransaction> findByStudent_Id(Long studentId);
}
