package domain;

public class Account {
    private String accountNumber;
    private String customerId;
    private double balance;
    private AccountType accountType;

    public Account(String accountNumber, AccountType accountType, double balance, String customerId) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = balance;
        this.accountType = accountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return "Account Number : " + accountNumber +
                "\nCustomer ID   : " + customerId +
                "\nAccount Type  : " + accountType +
                "\nBalance       : ₹" + String.format("%.2f", balance);
    }
}
