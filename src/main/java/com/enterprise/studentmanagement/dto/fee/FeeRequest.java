package com.enterprise.studentmanagement.dto.fee;

import com.enterprise.studentmanagement.domain.enums.FeeStatus;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record FeeRequest(
        @NotNull LocalDate paymentDate,
        @NotNull BigDecimal amount,
        String mode,
        String referenceNumber,
        String remarks,
        BigDecimal totalFee,
        BigDecimal paidFee,
        BigDecimal dueFee,
        FeeStatus feeStatus,
        @NotNull Long studentId) {
}
