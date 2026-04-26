package com.example.fakeBank.dto;

public class TransactionRequestDTO {
    private Long accountId;
    private double amount;

    public Long getAccountId() { return accountId; }
    public double getAmount() { return amount; }
}