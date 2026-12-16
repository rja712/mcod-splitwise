package com.splitwise.model.response;

import com.splitwise.model.entity.SplitType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record ExpenseResponse(
        Long id,
        Long groupId,
        Long payerId,
        BigDecimal amount,
        String description,
        SplitType splitType,
        LocalDateTime createdAt,
        List<ParticipantResponse> participants
) {
}
