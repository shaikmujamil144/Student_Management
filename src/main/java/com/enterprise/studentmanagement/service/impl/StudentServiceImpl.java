package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.domain.entity.Student;
import com.enterprise.studentmanagement.dto.student.StudentRequest;
import com.enterprise.studentmanagement.dto.student.StudentResponse;
import com.enterprise.studentmanagement.exception.BadRequestException;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.StudentMapper;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import com.enterprise.studentmanagement.service.StudentService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.lang.NonNull;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public StudentResponse create(StudentRequest request) {
        validateUnique(request, null);
        Department department = getDepartment(Objects.requireNonNull(request.departmentId(), "departmentId"));
        Student student = StudentMapper.toEntity(request, department);
        return StudentMapper.toResponse(studentRepository.save(student));
    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = getStudent(id);
        validateUnique(request, id);
        Department department = getDepartment(Objects.requireNonNull(request.departmentId(), "departmentId"));
        StudentMapper.updateEntity(student, request, department);
        return StudentMapper.toResponse(studentRepository.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return StudentMapper.toResponse(getStudent(id));
    }

    @Override
    public void delete(Long id) {
        Student student = getStudent(id);
        student.setDeleted(true);
        studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> search(String query, Pageable pageable) {
        return studentRepository.findByRollNumberContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query, query, pageable)
                .map(StudentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getLowAttendanceStudents() {
        return studentRepository.findByAttendancePercentageLessThanOrderByAttendancePercentageAsc(new BigDecimal("75"))
                .stream()
                .map(StudentMapper::toResponse)
                .toList();
    }

    private Student getStudent(@NonNull Long id) {
        return studentRepository.findById(Objects.requireNonNull(id, "id"))
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    private Department getDepartment(@NonNull Long departmentId) {
        return departmentRepository.findById(Objects.requireNonNull(departmentId, "departmentId"))
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + departmentId));
    }

    private void validateUnique(StudentRequest request, Long currentStudentId) {
        boolean rollExists = studentRepository.existsByRollNumber(request.rollNumber());
        boolean emailExists = studentRepository.existsByEmail(request.email());
        if (currentStudentId != null) {
            Student current = getStudent(currentStudentId);
            rollExists = rollExists && !current.getRollNumber().equals(request.rollNumber());
            emailExists = emailExists && !current.getEmail().equals(request.email());
        }
        if (rollExists) {
            throw new BadRequestException("Roll number already exists");
        }
        if (emailExists) {
            throw new BadRequestException("Email already exists");
        }
    }
}
