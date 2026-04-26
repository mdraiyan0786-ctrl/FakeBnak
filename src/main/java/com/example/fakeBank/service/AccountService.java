package com.example.fakeBank.service;

import com.example.fakeBank.dto.AccountDTO;
import com.example.fakeBank.dto.AccountRequestDTO;
import com.example.fakeBank.dto.AccountResponseDTO;
import com.example.fakeBank.entity.Account;
import com.example.fakeBank.entity.Transaction;
import com.example.fakeBank.exception.InsufficientBalanceException;
import com.example.fakeBank.exception.ResourceNotFoundException;
import com.example.fakeBank.mapper.AccountMapper;
import com.example.fakeBank.repository.AccountRepository;
import com.example.fakeBank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private TransactionRepository transactionRepo;

    // CREATE ACCOUNT
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {
        Account acc = AccountMapper.toEntity(dto);
        Account saved = repo.save(acc);
        return AccountMapper.toDTO(saved);
    }

    // DEPOSIT
    public AccountResponseDTO deposit(Long id, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);

        // ✅ SAVE TRANSACTION
        Transaction t = new Transaction();
        t.setToAccountId(id);
        t.setAmount(amount);
        t.setType("DEPOSIT");
        t.setTimestamp(LocalDateTime.now());
        transactionRepo.save(t);

        return AccountMapper.toDTO(acc);
    }

    // WITHDRAW
    public AccountResponseDTO withdraw(Long id, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        repo.save(acc);

        // ✅ SAVE TRANSACTION
        Transaction t = new Transaction();
        t.setFromAccountId(id);
        t.setAmount(amount);
        t.setType("WITHDRAW");
        t.setTimestamp(LocalDateTime.now());
        transactionRepo.save(t);

        return AccountMapper.toDTO(acc);
    }

    // TRANSFER
    @Transactional
    public void transfer(Long fromId, Long toId, double amount) {

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Account from = repo.findById(fromId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found"));

        Account to = repo.findById(toId)
                .orElseThrow(() -> new ResourceNotFoundException("Receiver not found"));

        if (from.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        repo.save(from);
        repo.save(to);

        // ✅ SAVE TRANSACTION
        Transaction t = new Transaction();
        t.setFromAccountId(fromId);
        t.setToAccountId(toId);
        t.setAmount(amount);
        t.setType("TRANSFER");
        t.setTimestamp(LocalDateTime.now());
        transactionRepo.save(t);
    }

    // GET ACCOUNT
    public AccountResponseDTO getAccount(Long id) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        return AccountMapper.toDTO(acc);
    }
}