package com.splitwise.model.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ParticipantRequest {

    private Long userId;
    private BigDecimal param;
}
