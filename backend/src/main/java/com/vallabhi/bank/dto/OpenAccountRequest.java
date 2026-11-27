package com.vallabhi.bank.dto;

import jakarta.validation.constraints.NotBlank;

public record OpenAccountRequest (
    @NotBlank(message = "Name is required") String customerName,
    @NotBlank(message = "Email is required") String email,
    @NotBlank(message = "Account Type is required") String accountType){};