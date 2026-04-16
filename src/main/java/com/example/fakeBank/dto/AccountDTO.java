package com.example.fakeBank.dto;

import com.example.fakeBank.entity.Account;

public class AccountDTO {

    private Long id;
    private String name;
    private double balance;

    public AccountDTO() {}

    // DTO from entity
    public AccountDTO(Account acc) {
        this.id = acc.getId();
        this.name = acc.getName();
        this.balance = acc.getBalance();
    }

    // Convert DTO to entity
    public Account toEntity() {
        Account acc = new Account();
        acc.setId(this.id); // optional
        acc.setName(this.name);
        acc.setBalance(this.balance);
        return acc;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
