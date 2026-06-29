package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.faculty.FacultyRequest;
import com.enterprise.studentmanagement.dto.faculty.FacultyResponse;
import java.util.List;

public interface FacultyService {
    FacultyResponse create(FacultyRequest request);
    FacultyResponse update(Long id, FacultyRequest request);
    FacultyResponse getById(Long id);
    List<FacultyResponse> getAll();
    void delete(Long id);
}
