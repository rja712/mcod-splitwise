package com.splitwise.model.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PayableResponse(
        Long id,
        Long groupId,
        Long payerId,
        Long receiverId,
        BigDecimal amount,
        LocalDateTime updatedAt
) {
}
