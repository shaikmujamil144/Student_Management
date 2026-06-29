package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.marks.MarkRequest;
import com.enterprise.studentmanagement.dto.marks.MarkResponse;
import java.util.List;

public interface MarkService {
    MarkResponse add(MarkRequest request);
    MarkResponse update(Long id, MarkRequest request);
    List<MarkResponse> getByStudent(Long studentId);
}
