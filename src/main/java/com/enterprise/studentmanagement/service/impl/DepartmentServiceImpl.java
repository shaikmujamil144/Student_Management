package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.dto.department.DepartmentRequest;
import com.enterprise.studentmanagement.dto.department.DepartmentResponse;
import com.enterprise.studentmanagement.exception.BadRequestException;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.DepartmentMapper;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.service.DepartmentService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponse create(DepartmentRequest request) {
        if (departmentRepository.findByCode(request.code()).isPresent()) {
            throw new BadRequestException("Department code already exists");
        }
        return DepartmentMapper.toResponse(departmentRepository.save(DepartmentMapper.toEntity(request)));
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentRequest request) {
        Department department = getDepartment(id);
        departmentRepository.findByCode(request.code())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BadRequestException("Department code already exists");
                });
        DepartmentMapper.updateEntity(department, request);
        return DepartmentMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getById(Long id) {
        return DepartmentMapper.toResponse(getDepartment(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAll() {
        return departmentRepository.findAll().stream().map(DepartmentMapper::toResponse).toList();
    }

    @Override
    public void delete(Long id) {
        Department department = getDepartment(id);
        department.setDeleted(true);
        departmentRepository.save(department);
    }

    private Department getDepartment(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + id));
    }
}
