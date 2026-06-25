package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String id;
    private Double amount;
    private String accountNumber;
    private String note;
    private LocalDateTime timestamp;
    private Type type;

    public Transaction(String id, Double amount, String accountNumber, String note, LocalDateTime timestamp, Type type) {
        this.id = id;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.note = note;
        this.timestamp = timestamp;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }
}
