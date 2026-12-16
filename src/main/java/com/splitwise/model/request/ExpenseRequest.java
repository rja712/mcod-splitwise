package com.splitwise.model.request;

import com.splitwise.model.entity.SplitType;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ExpenseRequest {

    private Long groupId;
    private Long payerId;
    private BigDecimal amount;
    private String description;
    private SplitType splitType;
    private List<ParticipantRequest> participants;
}
