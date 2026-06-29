package com.enterprise.studentmanagement.domain.entity;

import com.enterprise.studentmanagement.domain.enums.FeeStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Table(name = "fees")
public class FeeTransaction extends BaseEntity {

    @EqualsAndHashCode.Include
    @Column(nullable = false)
    private LocalDate paymentDate;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(length = 40)
    private String mode;

    @Column(length = 80)
    private String referenceNumber;

    @Column(length = 250)
    private String remarks;

    @Column(precision = 12, scale = 2)
    private BigDecimal totalFee;

    @Column(precision = 12, scale = 2)
    private BigDecimal paidFee;

    @Column(precision = 12, scale = 2)
    private BigDecimal dueFee;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private FeeStatus feeStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
}