package com.vallabhi.bank.exceptions;

public class AccountNotFoundException extends  RuntimeException{
    public AccountNotFoundException(String message) {
        super(message);
    }
}
