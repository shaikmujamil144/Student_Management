package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.department.DepartmentRequest;
import com.enterprise.studentmanagement.dto.department.DepartmentResponse;
import java.util.List;

public interface DepartmentService {
    DepartmentResponse create(DepartmentRequest request);
    DepartmentResponse update(Long id, DepartmentRequest request);
    DepartmentResponse getById(Long id);
    List<DepartmentResponse> getAll();
    void delete(Long id);
}
