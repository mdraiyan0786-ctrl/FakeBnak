package com.example.fakeBank.service;

import com.example.fakeBank.dto.AccountDTO;
import com.example.fakeBank.entity.Account;
import com.example.fakeBank.exception.InsufficientBalanceException;
import com.example.fakeBank.exception.ResourceNotFoundException;
import com.example.fakeBank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    public AccountDTO createAccount(Account acc) {
        Account saved = repo.save(acc);
        return new AccountDTO(saved);
    }

    public AccountDTO deposit(Long id, double amount) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);
        return new AccountDTO(acc);
    }

    public AccountDTO withdraw(Long id, double amount) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        acc.setBalance(acc.getBalance() - amount);
        repo.save(acc);
        return new AccountDTO(acc);
    }

    @Transactional
    public void transfer(Long fromId, Long toId, double amount) {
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
    }

    public AccountDTO getAccount(Long id) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return new AccountDTO(acc);
    }
}