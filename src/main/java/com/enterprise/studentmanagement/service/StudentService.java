package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.student.StudentRequest;
import com.enterprise.studentmanagement.dto.student.StudentResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {
    StudentResponse create(StudentRequest request);
    StudentResponse update(Long id, StudentRequest request);
    StudentResponse getById(Long id);
    void delete(Long id);
    Page<StudentResponse> search(String query, Pageable pageable);
    List<StudentResponse> getLowAttendanceStudents();
}
