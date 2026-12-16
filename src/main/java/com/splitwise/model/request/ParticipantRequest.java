package com.splitwise.model.request;

import java.math.BigDecimal;

public record ParticipantRequest(
        Long userId,
        BigDecimal param
) {
}
