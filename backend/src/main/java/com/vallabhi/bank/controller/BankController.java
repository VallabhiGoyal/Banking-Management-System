package com.vallabhi.bank.controller;

import com.vallabhi.bank.domain.Account;
import com.vallabhi.bank.dto.*;
import com.vallabhi.bank.service.BankService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BankController {
    private final BankService bankService;

    public BankController(BankService bankService){
        this.bankService = bankService;
    }

    //1. Open Account
    @PostMapping("/accounts")
    public ResponseEntity<Map<String, String>> openAccount(
            @Valid @RequestBody OpenAccountRequest request){

        String accountNumber = bankService.openAccount(
                request.customerName(), request.email(), request.accountType());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("accountNumber", accountNumber));
    }

    //2. Deposit
    @PostMapping("/accounts/{accountNumber}/deposit")
    public MessageResponse deposit(@PathVariable String accountNumber,
                                   @Valid @RequestBody AmountRequest request){
        bankService.deposit(accountNumber, request.amount(), request.note());
        return new MessageResponse("Deposit Successful");
    }

    //3. Withdraw
    @PostMapping("/accounts/{accountNumber}/withdraw")
    public MessageResponse withdraw(@PathVariable String accountNumber,
                                    @Valid @RequestBody AmountRequest request){
        bankService.withdraw(accountNumber, request.amount(), request.note());
        return new MessageResponse("Withdraw Successful");
    }

    //4. Transfer
    @PostMapping("/transfers")
    public MessageResponse transfer(@Valid @RequestBody TransferRequest request){
        bankService.transfer(request.fromAccount(), request.toAccount(),
                request.amount(), request.note());
        return new MessageResponse("Transfer Successful");
    }

    //5. Statement
    @GetMapping("/accounts/{accountNumber}/statement")
    public List<TransactionResponse> statement(@PathVariable String accountNumber){
        return bankService.getStatement(accountNumber).stream()
                .map(TransactionResponse::from).toList();
    }

    //6 & 7. List account, or search by customer name
    @GetMapping("/accounts")
    public List<AccountResponse> listAccounts(
            @RequestParam(required = false) String name){
        List<Account> accounts = (name == null || name.isBlank())
                ? bankService.listAccounts()
                : bankService.searchAccountsByCustomerName(name);
        return accounts.stream().map(AccountResponse::from).toList();
    }
}
