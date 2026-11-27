package com.vallabhi.bank.repository;

import com.vallabhi.bank.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findByAccountNumberOrderByTimestampDesc(String accountNumber);
}
