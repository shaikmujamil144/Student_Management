package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.FeeTransaction;
import com.enterprise.studentmanagement.dto.fee.FeeResponse;

public final class FeeMapper {

    private FeeMapper() {
    }

    public static FeeResponse toResponse(FeeTransaction transaction) {
        return new FeeResponse(
                transaction.getId(),
                transaction.getPaymentDate(),
                transaction.getAmount(),
                transaction.getMode(),
                transaction.getReferenceNumber(),
                transaction.getRemarks(),
                transaction.getTotalFee(),
                transaction.getPaidFee(),
                transaction.getDueFee(),
                transaction.getFeeStatus(),
                transaction.getStudent() != null ? transaction.getStudent().getId() : null,
                transaction.getStudent() != null ? transaction.getStudent().getFirstName() + " " + transaction.getStudent().getLastName() : null);
    }
}
