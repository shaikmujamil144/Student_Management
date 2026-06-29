package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Course;
import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.domain.entity.Faculty;
import com.enterprise.studentmanagement.dto.course.CourseRequest;
import com.enterprise.studentmanagement.dto.course.CourseResponse;
import com.enterprise.studentmanagement.exception.BadRequestException;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.CourseMapper;
import com.enterprise.studentmanagement.repository.CourseRepository;
import com.enterprise.studentmanagement.repository.DepartmentRepository;
import com.enterprise.studentmanagement.repository.FacultyRepository;
import com.enterprise.studentmanagement.service.CourseService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final FacultyRepository facultyRepository;

    @Override
    public CourseResponse create(CourseRequest request) {
        if (courseRepository.existsByCode(request.code())) {
            throw new BadRequestException("Course code already exists");
        }
        Department department = getDepartment(request.departmentId());
        Faculty faculty = request.facultyId() != null ? facultyRepository.findById(request.facultyId()).orElse(null) : null;
        Course course = Course.builder()
                .code(request.code())
                .title(request.title())
                .credits(request.credits())
                .description(request.description())
                .department(department)
                .faculty(faculty)
                .active(request.active() == null || request.active())
                .build();
        return CourseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    public CourseResponse update(Long id, CourseRequest request) {
        Course course = getCourse(id);
        if (courseRepository.existsByCode(request.code()) && !course.getCode().equals(request.code())) {
            throw new BadRequestException("Course code already exists");
        }
        Department department = getDepartment(request.departmentId());
        Faculty faculty = request.facultyId() != null ? facultyRepository.findById(request.facultyId()).orElse(null) : null;
        course.setCode(request.code());
        course.setTitle(request.title());
        course.setCredits(request.credits());
        course.setDescription(request.description());
        course.setDepartment(department);
        course.setFaculty(faculty);
        if (request.active() != null) {
            course.setActive(request.active());
        }
        return CourseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getById(Long id) {
        return CourseMapper.toResponse(getCourse(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> getAll() {
        return courseRepository.findAll().stream().map(CourseMapper::toResponse).toList();
    }

    @Override
    public void delete(Long id) {
        Course course = getCourse(id);
        course.setDeleted(true);
        courseRepository.save(course);
    }

    private Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
    }

    private Department getDepartment(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + departmentId));
    }
}
