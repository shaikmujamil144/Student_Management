package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.dto.department.DepartmentRequest;
import com.enterprise.studentmanagement.dto.department.DepartmentResponse;

public final class DepartmentMapper {

    private DepartmentMapper() {
    }

    public static Department toEntity(DepartmentRequest request) {
        return Department.builder()
                .code(request.code())
                .name(request.name())
                .description(request.description())
                .build();
    }

    public static void updateEntity(Department department, DepartmentRequest request) {
        department.setCode(request.code());
        department.setName(request.name());
        department.setDescription(request.description());
    }

    public static DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(department.getId(), department.getCode(), department.getName(), department.getDescription());
    }
}
