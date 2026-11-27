package com.vallabhi.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransferRequest (
        @NotBlank(message = "Sender Account is required") String fromAccount,
        @NotBlank(message = "Receiver account is required") String toAccount,
        @NotNull(message = "Amount is required")BigDecimal amount,
        String note){}