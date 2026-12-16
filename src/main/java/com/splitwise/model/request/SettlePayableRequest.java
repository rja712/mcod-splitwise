package com.splitwise.model.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SettlePayableRequest {

    private BigDecimal amount;
}
