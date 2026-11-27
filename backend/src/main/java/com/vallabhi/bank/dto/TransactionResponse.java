package com.vallabhi.bank.dto;

import com.vallabhi.bank.domain.Transaction;
import com.vallabhi.bank.domain.Type;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        String id,
        Type type,
        BigDecimal amount,
        BigDecimal balanceBefore,
        BigDecimal balanceAfter,
        String note,
        LocalDateTime timestamp){

    public static TransactionResponse from(Transaction t){
        return new TransactionResponse(t.getId(), t.getType(), t.getAmount(),
                t.getBalanceBefore(), t.getBalanceAfter(), t.getNote(), t.getTimestamp());
    }
}
