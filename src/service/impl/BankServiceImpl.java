package service.impl;

import domain.*;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import exceptions.ValidationException;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;
import util.Validation;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {
    
    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();

    private final Validation<String> validateAccountNumber = accountNumber -> {
        if(accountNumber == null || !accountNumber.matches("^AC\\d{6}$"))
            throw new ValidationException("Invalid account number");
    };

    private final Validation<String> validateName = name -> {
        if(name == null || name.isBlank()) throw new ValidationException("Name is required");
    };

    private final Validation<String> validateEmail = email -> {
        if(email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new ValidationException("Invalid email format");
    };

    private final Validation<String> validateType = type -> {
        if(type == null || !(type.equalsIgnoreCase("SAVINGS") || type.equalsIgnoreCase("CURRENT")))
            throw new ValidationException("Type must be SAVINGS or CURRENT");
    };

    private final Validation<Double> validateAmountPositive = amount -> {
        if(amount == null || amount <= 0)
            throw new ValidationException("Please enter valid amount");
    };

    @Override
    public String openAccount(String name, String email, String accountType) {
        validateName.validate(name);
        validateEmail.validate(email);
        validateType.validate(accountType);

        if(customerRepository.findByEmail(email).isPresent()){
            throw new ValidationException("Customer already exists.");
        }

        String customerId = UUID.randomUUID().toString();

        //create customer
        Customer customer = new Customer(customerId, name, email);
        customerRepository.save(customer);

        //create account
        String accountNumber = getAccountNumber();
        Account account = new Account(accountNumber, AccountType.valueOf(accountType.toUpperCase()), (double) 0 ,customerId);
        accountRepository.save(account);

        return accountNumber;
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {
        validateAccountNumber.validate(accountNumber);
        validateAmountPositive.validate(amount);
        Account account = getAccount(accountNumber);
        double before = account.getBalance();

        account.setBalance(before + amount);

        double after = account.getBalance();

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                amount,
                account.getAccountNumber(),
                before,
                after,
                note,
                LocalDateTime.now(),
                Type.DEPOSIT
        );
        transactionRepository.add(transaction);
    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        validateAccountNumber.validate(accountNumber);
        validateAmountPositive.validate(amount);
        Account account = getAccount(accountNumber);
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient Balance");
        }
        double before = account.getBalance();

        account.setBalance(before - amount);

        double after = account.getBalance();

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                amount,
                account.getAccountNumber(),
                before,
                after,
                note,
                LocalDateTime.now(),
                Type.WITHDRAW
        );
        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String senderAccountNumber, String receiverAccountNumber, Double amount, String note) {
        validateAccountNumber.validate(senderAccountNumber);
        validateAccountNumber.validate(receiverAccountNumber);
        validateAmountPositive.validate(amount);
        if(senderAccountNumber.equals(receiverAccountNumber))
            throw new ValidationException("Cannot transfer to your own account");
        Account senderAccount = getAccount(senderAccountNumber);
        Account receiverAccount = getAccount(receiverAccountNumber);
        if (senderAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient Balance");
        }
        double senderBefore = senderAccount.getBalance();

        senderAccount.setBalance(senderBefore - amount);

        double senderAfter = senderAccount.getBalance();

        transactionRepository.add(new Transaction(
                UUID.randomUUID().toString(),
                amount,
                senderAccount.getAccountNumber(),
                senderBefore,
                senderAfter,
                note,
                LocalDateTime.now(),
                Type.TRANSFER_OUT
        ));

        double receiverBefore = receiverAccount.getBalance();

        receiverAccount.setBalance(receiverBefore + amount);

        double receiverAfter = receiverAccount.getBalance();

        transactionRepository.add(new Transaction(
                UUID.randomUUID().toString(),
                amount,
                receiverAccount.getAccountNumber(),
                receiverBefore,
                receiverAfter,
                note,
                LocalDateTime.now(),
                Type.TRANSFER_IN
        ));
    }

    @Override
    public List<Transaction> getStatement(String account) {

        validateAccountNumber.validate(account);
        getAccount(account);

        return transactionRepository.findByAccount(account)
                .stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> searchAccountsByCustomerName(String q) {
        String query = (q == null) ? "" : q.toLowerCase();

        return customerRepository.findAll().stream()
                .filter(c -> c.getName().toLowerCase().contains(query))
                .flatMap(c -> accountRepository.findByCustomerId(c.getId()).stream())
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    private String getAccountNumber() {
        int size = accountRepository.findAll().size() + 1;
        return String.format("AC%06d", size);
    }

    private Account getAccount(String accountNumber){
        validateAccountNumber.validate(accountNumber);

        return accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }
}
