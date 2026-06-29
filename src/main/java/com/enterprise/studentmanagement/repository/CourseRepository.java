package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.Course;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCode(String code);
    boolean existsByCode(String code);
    List<Course> findByFaculty_Id(Long facultyId);
}
