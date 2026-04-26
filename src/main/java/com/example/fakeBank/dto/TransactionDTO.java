package com.example.fakeBank.dto;

import com.example.fakeBank.entity.Transaction;

import java.time.LocalDateTime;

public class TransactionDTO {

        private Long id;
        private Long fromAccountId;
        private Long toAccountId;
        private double amount;
        private String type;
        private LocalDateTime timestamp;

        // ✅ ADD THIS CONSTRUCTOR
        public TransactionDTO(Transaction t) {
            this.id = t.getId();
            this.fromAccountId = t.getFromAccountId();
            this.toAccountId = t.getToAccountId();
            this.amount = t.getAmount();
            this.type = t.getType();
            this.timestamp = t.getTimestamp();
        }

        // getters & setters

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getFromAccountId() {
            return fromAccountId;
        }

        public void setFromAccountId(Long fromAccountId) {
            this.fromAccountId = fromAccountId;
        }

        public Long getToAccountId() {
            return toAccountId;
        }

        public void setToAccountId(Long toAccountId) {
            this.toAccountId = toAccountId;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    public String getDirection(Long accountId) {
        if (accountId.equals(fromAccountId)) return "DEBIT";
        if (accountId.equals(toAccountId)) return "CREDIT";
        return "UNKNOWN";
    }
    private Long accountId;

    public Long getAccountId() {
        return accountId;
    }
}
