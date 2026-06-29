package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.FeeTransaction;
import com.enterprise.studentmanagement.domain.entity.Student;
import com.enterprise.studentmanagement.domain.enums.FeeStatus;
import com.enterprise.studentmanagement.dto.fee.FeeRequest;
import com.enterprise.studentmanagement.dto.fee.FeeResponse;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.FeeMapper;
import com.enterprise.studentmanagement.repository.FeeRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import com.enterprise.studentmanagement.service.FeeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class FeeServiceImpl implements FeeService {

    private final FeeRepository feeRepository;
    private final StudentRepository studentRepository;

    @Override
    public FeeResponse addPayment(FeeRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.studentId()));
        FeeTransaction transaction = FeeTransaction.builder()
                .paymentDate(request.paymentDate())
                .amount(request.amount())
                .mode(request.mode())
                .referenceNumber(request.referenceNumber())
                .remarks(request.remarks())
                .totalFee(request.totalFee())
                .paidFee(request.paidFee())
                .dueFee(request.dueFee())
                .feeStatus(request.feeStatus() == null ? FeeStatus.PARTIAL : request.feeStatus())
                .student(student)
                .build();
        return FeeMapper.toResponse(feeRepository.save(transaction));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeeResponse> getByStudent(Long studentId) {
        return feeRepository.findByStudent_Id(studentId).stream().map(FeeMapper::toResponse).toList();
    }
}
