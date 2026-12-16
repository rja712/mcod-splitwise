package com.splitwise.model.response;

import java.math.BigDecimal;

public record ParticipantResponse(
        Long userId,
        BigDecimal param,
        BigDecimal amount
) {
}
