package domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String id;
    private Double amount;
    private String accountNumber;
    private String note;
    private LocalDateTime timestamp;
    private Type type;
    private double balanceBefore;
    private double balanceAfter;

    public Transaction(String id, Double amount, String accountNumber, double balanceBefore, double balanceAfter, String note, LocalDateTime timestamp, Type type) {

        this.id = id;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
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

    public double getBalanceBefore() {
        return balanceBefore;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "Transaction ID : " + id +
                "\nDate           : " + timestamp.format(formatter) +
                "\nType           : " + type +
                "\nAmount         : ₹" + String.format("%.2f", amount) +
                "\nBalance Before : ₹" + String.format("%.2f", balanceBefore) +
                "\nBalance After  : ₹" + String.format("%.2f", balanceAfter) +
                "\nNote           : " + note;
    }
}
