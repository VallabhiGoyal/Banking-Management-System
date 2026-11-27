package com.vallabhi.bank.service;

import com.vallabhi.bank.domain.Account;
import com.vallabhi.bank.domain.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface BankService {
    String openAccount(String name, String email, String accountType);
    List<Account> listAccounts();

    void deposit(String accountNumber, BigDecimal amount, String note);
    void withdraw(String accountNumber, BigDecimal amount, String note);
    void transfer(String senderAccountNumber, String receiverAccountNumber, BigDecimal amount, String note);

    List<Transaction> getStatement(String account);
    List<Account> searchAccountsByCustomerName(String q);
}
