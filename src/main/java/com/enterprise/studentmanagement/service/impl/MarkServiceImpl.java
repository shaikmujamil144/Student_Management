package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Course;
import com.enterprise.studentmanagement.domain.entity.Faculty;
import com.enterprise.studentmanagement.domain.entity.MarkRecord;
import com.enterprise.studentmanagement.domain.entity.Student;
import com.enterprise.studentmanagement.domain.enums.Grade;
import com.enterprise.studentmanagement.dto.marks.MarkRequest;
import com.enterprise.studentmanagement.dto.marks.MarkResponse;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.MarkMapper;
import com.enterprise.studentmanagement.repository.CourseRepository;
import com.enterprise.studentmanagement.repository.FacultyRepository;
import com.enterprise.studentmanagement.repository.MarkRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import com.enterprise.studentmanagement.service.MarkService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final FacultyRepository facultyRepository;

    @Override
    public MarkResponse add(MarkRequest request) {
        return MarkMapper.toResponse(markRepository.save(buildRecord(new MarkRecord(), request)));
    }

    @Override
    public MarkResponse update(Long id, MarkRequest request) {
        MarkRecord record = markRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mark not found with id " + id));
        return MarkMapper.toResponse(markRepository.save(buildRecord(record, request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarkResponse> getByStudent(Long studentId) {
        return markRepository.findByStudent_Id(studentId).stream().map(MarkMapper::toResponse).toList();
    }

    private MarkRecord buildRecord(MarkRecord record, MarkRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.studentId()));
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + request.courseId()));
        Faculty faculty = request.facultyId() != null ? facultyRepository.findById(request.facultyId()).orElse(null) : null;
        BigDecimal totalMarks = request.obtainedMarks();
        BigDecimal averageMarks = request.maxMarks().compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : request.obtainedMarks().multiply(BigDecimal.valueOf(100)).divide(request.maxMarks(), 2, RoundingMode.HALF_UP);
        boolean passResult = request.obtainedMarks().compareTo(request.maxMarks().multiply(BigDecimal.valueOf(0.4))) >= 0;
        Grade grade = determineGrade(averageMarks);
        record.setAssessmentName(request.assessmentName());
        record.setMaxMarks(request.maxMarks());
        record.setObtainedMarks(request.obtainedMarks());
        record.setTotalMarks(totalMarks);
        record.setAverageMarks(averageMarks);
        record.setPassResult(passResult);
        record.setGrade(grade);
        record.setStudent(student);
        record.setCourse(course);
        record.setFaculty(faculty);
        return record;
    }

    private Grade determineGrade(BigDecimal average) {
        if (average.compareTo(BigDecimal.valueOf(90)) >= 0) return Grade.A_PLUS;
        if (average.compareTo(BigDecimal.valueOf(80)) >= 0) return Grade.A;
        if (average.compareTo(BigDecimal.valueOf(75)) >= 0) return Grade.A_MINUS;
        if (average.compareTo(BigDecimal.valueOf(70)) >= 0) return Grade.B_PLUS;
        if (average.compareTo(BigDecimal.valueOf(60)) >= 0) return Grade.B;
        if (average.compareTo(BigDecimal.valueOf(50)) >= 0) return Grade.C;
        if (average.compareTo(BigDecimal.valueOf(40)) >= 0) return Grade.D;
        return Grade.F;
    }
}
