package com.example.fakeBank.dto;

public class AccountResponseDTO {
    private Long id;
    private String name;
    private double balance;

    public AccountResponseDTO(Long id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
}
