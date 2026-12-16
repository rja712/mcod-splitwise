package com.splitwise.model.entity;

import lombok.Data;

import java.math.BigDecimal;

/** One item in the expenses.participants JSON. */
@Data
public class ExpenseParticipant {

    private Long userId;
    private BigDecimal param;
}
