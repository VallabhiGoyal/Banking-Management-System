package com.vallabhi.bank.dto;

import com.vallabhi.bank.domain.Account;
import com.vallabhi.bank.domain.AccountType;

import java.math.BigDecimal;

public record AccountResponse(
        String accountNumber,
        AccountType accountType,
        BigDecimal balance,
        String customerId){

    public static AccountResponse from(Account a){
        return new AccountResponse(a.getAccountNumber(), a.getAccountType(),
                a.getBalance(), a.getCustomerId());
    }
}