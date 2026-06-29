package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.AttendanceRecord;
import com.enterprise.studentmanagement.domain.entity.Course;
import com.enterprise.studentmanagement.domain.entity.Faculty;
import com.enterprise.studentmanagement.domain.entity.Student;
import com.enterprise.studentmanagement.dto.attendance.AttendanceRequest;
import com.enterprise.studentmanagement.dto.attendance.AttendanceResponse;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.AttendanceMapper;
import com.enterprise.studentmanagement.repository.AttendanceRepository;
import com.enterprise.studentmanagement.repository.CourseRepository;
import com.enterprise.studentmanagement.repository.FacultyRepository;
import com.enterprise.studentmanagement.repository.StudentRepository;
import com.enterprise.studentmanagement.service.AttendanceService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final FacultyRepository facultyRepository;

    @Override
    public AttendanceResponse mark(AttendanceRequest request) {
        AttendanceRecord record = buildRecord(new AttendanceRecord(), request);
        return AttendanceMapper.toResponse(attendanceRepository.save(record));
    }

    @Override
    public AttendanceResponse update(Long id, AttendanceRequest request) {
        AttendanceRecord record = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found with id " + id));
        return AttendanceMapper.toResponse(attendanceRepository.save(buildRecord(record, request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getByStudent(Long studentId) {
        return attendanceRepository.findByStudent_Id(studentId).stream().map(AttendanceMapper::toResponse).toList();
    }

    private AttendanceRecord buildRecord(AttendanceRecord record, AttendanceRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.studentId()));
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + request.courseId()));
        Faculty faculty = request.markedById() != null ? facultyRepository.findById(request.markedById()).orElse(null) : null;
        record.setAttendanceDate(request.attendanceDate());
        record.setStatus(request.status());
        record.setRemarks(request.remarks());
        record.setStudent(student);
        record.setCourse(course);
        record.setMarkedBy(faculty);
        return record;
    }
}
