package com.example.fakeBank.dto;

public class TransferDTO {
    private Long fromId;
    private Long toId;
    private double amount;

    public Long getFromId() { return fromId; }
    public void setFromId(Long fromId) { this.fromId = fromId; }

    public Long getToId() { return toId; }
    public void setToId(Long toId) { this.toId = toId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}