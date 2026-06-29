package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.Course;
import com.enterprise.studentmanagement.dto.course.CourseResponse;

public final class CourseMapper {

    private CourseMapper() {
    }

    public static CourseResponse toResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getCode(),
                course.getTitle(),
                course.getCredits(),
                course.getDescription(),
                course.getDepartment() != null ? course.getDepartment().getId() : null,
                course.getDepartment() != null ? course.getDepartment().getName() : null,
                course.getFaculty() != null ? course.getFaculty().getId() : null,
                course.getFaculty() != null ? course.getFaculty().getFirstName() + " " + course.getFaculty().getLastName() : null,
                course.isActive());
    }
}
