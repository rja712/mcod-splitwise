package com.splitwise.model.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PayableResponse {

    private Long id;
    private Long groupId;
    private Long payerId;
    private Long receiverId;
    private BigDecimal amount;
    private LocalDateTime updatedAt;
}
