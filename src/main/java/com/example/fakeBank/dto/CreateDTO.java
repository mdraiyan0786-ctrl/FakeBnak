package com.example.fakeBank.dto;

import com.example.fakeBank.entity.Transaction;

import java.time.LocalDateTime;

public class CreateDTO {
    private Long id;
    private Long fromAccountId;
    private Long toAccountId;
    private double amount;
    private String type;
    private LocalDateTime timestamp;

    public void TransactionDTO(Transaction t) {
        this.id = t.getId();
        this.fromAccountId = t.getFromAccountId();
        this.toAccountId = t.getToAccountId();
        this.amount = t.getAmount();
        this.type = t.getType();
        this.timestamp = t.getTimestamp();
    }
}
