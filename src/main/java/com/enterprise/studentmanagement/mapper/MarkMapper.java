package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.MarkRecord;
import com.enterprise.studentmanagement.dto.marks.MarkResponse;

public final class MarkMapper {

    private MarkMapper() {
    }

    public static MarkResponse toResponse(MarkRecord record) {
        return new MarkResponse(
                record.getId(),
                record.getAssessmentName(),
                record.getMaxMarks(),
                record.getObtainedMarks(),
                record.getTotalMarks(),
                record.getAverageMarks(),
                record.isPassResult(),
                record.getGrade(),
                record.getStudent() != null ? record.getStudent().getId() : null,
                record.getStudent() != null ? record.getStudent().getFirstName() + " " + record.getStudent().getLastName() : null,
                record.getCourse() != null ? record.getCourse().getId() : null,
                record.getCourse() != null ? record.getCourse().getTitle() : null,
                record.getFaculty() != null ? record.getFaculty().getId() : null,
                record.getFaculty() != null ? record.getFaculty().getFirstName() + " " + record.getFaculty().getLastName() : null);
    }
}
