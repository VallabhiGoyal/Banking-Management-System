package com.vallabhi.bank.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "transactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Transaction {
    @Id
    private String id;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    private String accountNumber;

    @Column(precision = 19, scale = 2)
    private BigDecimal balanceBefore;

    @Column(precision = 19, scale = 2)
    private BigDecimal balanceAfter;

    private String note;

    @Column(name = "created_at")
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private Type type;
}
