package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.domain.entity.Faculty;
import com.enterprise.studentmanagement.dto.faculty.FacultyRequest;
import com.enterprise.studentmanagement.dto.faculty.FacultyResponse;
import com.enterprise.studentmanagement.exception.BadRequestException;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.FacultyMapper;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.repository.FacultyRepository;
import com.enterprise.studentmanagement.service.FacultyService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository facultyRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public FacultyResponse create(FacultyRequest request) {
        validateFacultyUniqueness(request, null);
        Department department = getDepartment(request.departmentId());
        Faculty faculty = Faculty.builder()
                .employeeId(request.employeeId())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .designation(request.designation())
                .department(department)
                .build();
        return FacultyMapper.toResponse(facultyRepository.save(faculty));
    }

    @Override
    public FacultyResponse update(Long id, FacultyRequest request) {
        Faculty faculty = getFaculty(id);
        validateFacultyUniqueness(request, id);
        Department department = getDepartment(request.departmentId());
        faculty.setEmployeeId(request.employeeId());
        faculty.setFirstName(request.firstName());
        faculty.setLastName(request.lastName());
        faculty.setEmail(request.email());
        faculty.setPhone(request.phone());
        faculty.setDesignation(request.designation());
        faculty.setDepartment(department);
        return FacultyMapper.toResponse(facultyRepository.save(faculty));
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyResponse getById(Long id) {
        return FacultyMapper.toResponse(getFaculty(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyResponse> getAll() {
        return facultyRepository.findAll().stream().map(FacultyMapper::toResponse).toList();
    }

    @Override
    public void delete(Long id) {
        Faculty faculty = getFaculty(id);
        faculty.setDeleted(true);
        facultyRepository.save(faculty);
    }

    private Faculty getFaculty(Long id) {
        return facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with id " + id));
    }

    private Department getDepartment(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + departmentId));
    }

    private void validateFacultyUniqueness(FacultyRequest request, Long currentId) {
        if (facultyRepository.existsByEmployeeId(request.employeeId())) {
            Faculty existing = facultyRepository.findByEmployeeId(request.employeeId()).orElse(null);
            if (existing != null && (currentId == null || !existing.getId().equals(currentId))) {
                throw new BadRequestException("Employee ID already exists");
            }
        }
        if (facultyRepository.existsByEmail(request.email())) {
            Faculty existing = facultyRepository.findAll().stream().filter(item -> request.email().equals(item.getEmail())).findFirst().orElse(null);
            if (existing != null && (currentId == null || !existing.getId().equals(currentId))) {
                throw new BadRequestException("Faculty email already exists");
            }
        }
    }
}
