package com.enterprise.studentmanagement.domain.entity;

import com.enterprise.studentmanagement.domain.enums.Grade;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "marks")
public class MarkRecord extends BaseEntity {

    @EqualsAndHashCode.Include
    @Column(nullable = false, length = 150)
    private String assessmentName;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal maxMarks;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal obtainedMarks;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalMarks;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal averageMarks;

    @Column(nullable = false)
    private boolean passResult;

    @Column(nullable = false, length = 10)
    private Grade grade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "faculty_id")
    private Faculty faculty;
}