package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.Department;
import com.enterprise.studentmanagement.domain.entity.Student;
import com.enterprise.studentmanagement.dto.student.StudentRequest;
import com.enterprise.studentmanagement.dto.student.StudentResponse;
import org.springframework.lang.NonNull;

public final class StudentMapper {

    private StudentMapper() {
    }

    public static Student toEntity(@NonNull StudentRequest request, @NonNull Department department) {
        Student student = Student.builder()
                .rollNumber(request.rollNumber())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .address(request.address())
                .gender(request.gender())
                .semester(request.semester())
                .admissionDate(request.admissionDate())
                .photoUrl(request.photoUrl())
                .cgpa(request.cgpa())
                .attendancePercentage(request.attendancePercentage())
                .totalFee(request.totalFee())
                .paidFee(request.paidFee())
                .dueFee(request.dueFee())
                .department(department)
                .build();
        return student;
    }

    public static void updateEntity(@NonNull Student student, @NonNull StudentRequest request, @NonNull Department department) {
        student.setRollNumber(request.rollNumber());
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setPhone(request.phone());
        student.setAddress(request.address());
        student.setGender(request.gender());
        student.setSemester(request.semester());
        student.setAdmissionDate(request.admissionDate());
        student.setPhotoUrl(request.photoUrl());
        student.setCgpa(request.cgpa());
        student.setAttendancePercentage(request.attendancePercentage());
        student.setTotalFee(request.totalFee());
        student.setPaidFee(request.paidFee());
        student.setDueFee(request.dueFee());
        student.setDepartment(department);
    }

    public static StudentResponse toResponse(@NonNull Student student) {
        Department department = student.getDepartment();
        return new StudentResponse(
                student.getId(),
                student.getRollNumber(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getAddress(),
                student.getGender(),
                student.getSemester(),
                student.getAdmissionDate(),
                student.getPhotoUrl(),
                student.getCgpa(),
                student.getAttendancePercentage(),
                student.getTotalFee(),
                student.getPaidFee(),
                student.getDueFee(),
                department != null ? department.getId() : null,
                department != null ? department.getName() : null);
    }
}
