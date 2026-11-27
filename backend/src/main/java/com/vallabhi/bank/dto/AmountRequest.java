package com.vallabhi.bank.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AmountRequest(
        @NotNull(message = "Amount is Required") BigDecimal amount,
        String note) {}