package com.vallabhi.bank.service.impl;

import com.vallabhi.bank.domain.*;
import com.vallabhi.bank.exceptions.AccountNotFoundException;
import com.vallabhi.bank.exceptions.InsufficientFundsException;
import com.vallabhi.bank.exceptions.ValidationException;
import com.vallabhi.bank.repository.AccountRepository;
import com.vallabhi.bank.repository.CustomerRepository;
import com.vallabhi.bank.repository.TransactionRepository;
import com.vallabhi.bank.service.BankService;
import com.vallabhi.bank.util.Validation;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class BankServiceImpl implements BankService {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("1000000000");

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;

    public BankServiceImpl(AccountRepository accountRepository,
                           CustomerRepository customerRepository,
                           TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    //----- validations -----
    private final Validation<String> validateAccountNumber = accountNumber -> {
        if (accountNumber == null || !accountNumber.matches("^AC\\d{6}$"))
            throw new ValidationException("Invalid account number");
    };

    private final Validation<String> validateName = name -> {
        if (name == null || name.isBlank())
            throw new ValidationException("Name is required");
    };

    private final Validation<String> validateEmail = email -> {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new ValidationException("Invalid email format");
    };

    private final Validation<String> validateType = type -> {
        if (type == null || !(type.equalsIgnoreCase("SAVINGS") || type.equalsIgnoreCase("CURRENT")))
            throw new ValidationException("Type must be SAVINGS or CURRENT");
    };

    private final Validation<BigDecimal> validateAmountPositive = amount -> {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new ValidationException("Please enter valid amount");
        if (amount.stripTrailingZeros().scale() > 2)
            throw new ValidationException("Amount can have at most 2 decimal places");
        if (amount.compareTo(MAX_AMOUNT) > 0)
            throw new ValidationException("Amount is too large");
    };

    //----- operations -----
    @Override
    @Transactional
    public String openAccount(String name, String email, String accountType) {
        validateName.validate(name);
        validateEmail.validate(email == null ? null : email.trim());
        validateType.validate(accountType == null ? null : accountType.trim());

        String cleanName = name.trim();
        String cleanEmail = email.trim().toLowerCase(Locale.ROOT);
        String cleanType = accountType.trim().toUpperCase(Locale.ROOT);

        if (customerRepository.findByEmail(cleanEmail).isPresent()) {
            throw new ValidationException("Customer already exists.");
        }

        // create customer
        String customerId = UUID.randomUUID().toString();
        customerRepository.save(new Customer(customerId, cleanName, cleanEmail));

        // create account
        String accountNumber = generateAccountNumber();
        Account account = new Account(accountNumber,
                AccountType.valueOf(cleanType),
                BigDecimal.ZERO,
                customerId);
        accountRepository.save(account);

        return accountNumber;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Account> listAccounts() {
        return accountRepository.findAll(Sort.by("accountNumber"));
    }

    @Override
    @Transactional
    public void deposit(String accountNumber, BigDecimal amount, String note) {
        validateAmountPositive.validate(amount);
        Account account = getAccountForUpdate(accountNumber);

        BigDecimal before = account.getBalance();
        BigDecimal after = before.add(amount);

        applyChange(account, before, after, amount, note, Type.DEPOSIT);
    }

    @Override
    @Transactional
    public void withdraw(String accountNumber, BigDecimal amount, String note) {
        validateAmountPositive.validate(amount);
        Account account = getAccountForUpdate(accountNumber);

        BigDecimal before = account.getBalance();
        if (before.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient Balance");
        }
        BigDecimal after = before.subtract(amount);

        applyChange(account, before, after, amount, note, Type.WITHDRAW);
    }

    @Override
    @Transactional
    public void transfer(String senderNo, String receiverNo, BigDecimal amount, String note) {
        validateAccountNumber.validate(senderNo);
        validateAccountNumber.validate(receiverNo);
        validateAmountPositive.validate(amount);

        if (senderNo.equals(receiverNo)) {
            throw new ValidationException("Cannot transfer to your own account");
        }

        // lock in alphabetical order to avoid deadlock
        String first = senderNo.compareTo(receiverNo) < 0 ? senderNo : receiverNo;
        String second = first.equals(senderNo) ? receiverNo : senderNo;
        Account a1 = getAccountForUpdate(first);
        Account a2 = getAccountForUpdate(second);

        Account sender = a1.getAccountNumber().equals(senderNo) ? a1 : a2;
        Account receiver = (sender == a1) ? a2 : a1;

        BigDecimal senderBefore = sender.getBalance();
        if (senderBefore.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient Balance");
        }
        BigDecimal receiverBefore = receiver.getBalance();

        applyChange(sender, senderBefore, senderBefore.subtract(amount),
                amount, note, Type.TRANSFER_OUT);
        applyChange(receiver, receiverBefore, receiverBefore.add(amount),
                amount, note, Type.TRANSFER_IN);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> getStatement(String account) {
        getAccount(account);
        return transactionRepository.findByAccountNumberOrderByTimestampDesc(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Account> searchAccountsByCustomerName(String q) {
        String query = (q == null) ? "" : q.trim();

        return customerRepository.findByNameContainingIgnoreCase(query).stream()
                .flatMap(c -> accountRepository.findByCustomerId(c.getId()).stream())
                .sorted(java.util.Comparator.comparing(Account::getAccountNumber))
                .toList();
    }

    //----- helpers -----

    /** Updates the balance and records the transaction, so the logic lives in one place. */
    private void applyChange(Account account, BigDecimal before, BigDecimal after,
                             BigDecimal amount, String note, Type type) {
        account.setBalance(after);
        accountRepository.save(account);

        transactionRepository.save(new Transaction(
                UUID.randomUUID().toString(),
                amount,
                account.getAccountNumber(),
                before,
                after,
                note,
                LocalDateTime.now(),
                type));
    }

    private String generateAccountNumber() {
        int next = accountRepository.findTopByOrderByAccountNumberDesc()
                .map(a -> Integer.parseInt(a.getAccountNumber().substring(2)) + 1)
                .orElse(1);
        return String.format("AC%06d", next);
    }

    private Account getAccount(String accountNumber) {
        validateAccountNumber.validate(accountNumber);
        return accountRepository.findById(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }

    private Account getAccountForUpdate(String accountNumber) {
        validateAccountNumber.validate(accountNumber);
        return accountRepository.findByIdForUpdate(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }
}