package com.splitwise.model.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ParticipantResponse {

    private Long userId;
    private BigDecimal param;
    private BigDecimal amount;
}
