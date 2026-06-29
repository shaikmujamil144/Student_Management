package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.fee.FeeRequest;
import com.enterprise.studentmanagement.dto.fee.FeeResponse;
import java.util.List;

public interface FeeService {
    FeeResponse addPayment(FeeRequest request);
    List<FeeResponse> getByStudent(Long studentId);
}
