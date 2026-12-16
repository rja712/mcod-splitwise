package com.splitwise.model.entity;

import java.math.BigDecimal;

/** One item in the expenses.participants JSON. */
public record ExpenseParticipant(
        Long userId,
        BigDecimal param
) {
}
