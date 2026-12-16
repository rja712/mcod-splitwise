package com.splitwise.model.request;

import java.math.BigDecimal;

public record SettlePayableRequest(
        BigDecimal amount
) {
}
