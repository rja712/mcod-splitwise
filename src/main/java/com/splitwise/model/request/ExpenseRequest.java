package com.splitwise.model.request;

import com.splitwise.model.entity.SplitType;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseRequest(
        Long groupId,
        Long payerId,
        BigDecimal amount,
        String description,
        SplitType splitType,
        List<ParticipantRequest> participants
) {
}
