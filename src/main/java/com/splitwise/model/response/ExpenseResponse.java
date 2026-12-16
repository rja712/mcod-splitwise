package com.splitwise.model.response;

import com.splitwise.model.entity.SplitType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ExpenseResponse {

    private Long id;
    private Long groupId;
    private Long payerId;
    private BigDecimal amount;
    private String description;
    private SplitType splitType;
    private LocalDateTime createdAt;
    private List<ParticipantResponse> participants;
}
