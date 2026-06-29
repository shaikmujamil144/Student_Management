package com.enterprise.studentmanagement.dto.fee;

import com.enterprise.studentmanagement.domain.enums.FeeStatus;
import java.math.BigDecimal;
import java.time.LocalDate;

public record FeeResponse(
        Long id,
        LocalDate paymentDate,
        BigDecimal amount,
        String mode,
        String referenceNumber,
        String remarks,
        BigDecimal totalFee,
        BigDecimal paidFee,
        BigDecimal dueFee,
        FeeStatus feeStatus,
        Long studentId,
        String studentName) {
}
