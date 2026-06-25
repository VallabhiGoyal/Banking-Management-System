package service.impl;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.BankService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {
    
    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();

    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerId = UUID.randomUUID().toString();

        //CHANGE later --> 10 + 1 == AC000011
        //String accountNumber = UUID.randomUUID().toString();
        String accountNumber = getAccountNumber();
        Account account = new Account(accountNumber, accountType, (double) 0 ,customerId);

        //SAVE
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
        Account account = accountRepository.findByNumber(accountNumber).orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
        account.setBalance(account.getBalance() + amount);
        Transaction transaction = new Transaction(account.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.DEPOSIT);
        transactionRepository.add(transaction);
    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNumber).orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }
        account.setBalance(account.getBalance() - amount);
        Transaction transaction = new Transaction(account.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.WITHDRAW);
        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String senderAccountNumber, String receiverAccountNumber, Double amount, String note) {
        if(senderAccountNumber.equals(receiverAccountNumber))
            throw new RuntimeException("Cannot transfer to your own account");
        Account senderAccount = accountRepository.findByNumber(senderAccountNumber).orElseThrow(() -> new RuntimeException("Sender's Account not found: " + senderAccountNumber));
        Account receiverAccount = accountRepository.findByNumber(receiverAccountNumber).orElseThrow(() -> new RuntimeException("Receiver's Account not found: " + receiverAccountNumber));
//        withdraw(senderAccountNumber, amount, "Transferred to: " + receiverAccountNumber + note);
//        deposit(receiverAccountNumber, amount, "Deposited from: "  + senderAccountNumber + note);
        if (senderAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }
        senderAccount.setBalance(senderAccount.getBalance() - amount);
        receiverAccount.setBalance(receiverAccount.getBalance() + amount);

        transactionRepository.add(new Transaction(senderAccount.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), Type.TRANSFER_OUT));

        transactionRepository.add(new Transaction(receiverAccount.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), Type.TRANSFER_OUT));
    }

    @Override
    public List<Transaction> getStatement(String account) {
        return transactionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> searchAccountsByCustomerName(String q) {
        String query = (q == null) ? "" : q.toLowerCase();
        List<Account> result = new ArrayList<>();

        return result;
    }

    private String getAccountNumber() {
        int size = accountRepository.findAll().size() + 1;
        return String.format("AC%06d", size);
    }
}
