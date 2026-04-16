package com.example.fakeBank.controller;

import com.example.fakeBank.dto.AccountDTO;
import com.example.fakeBank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    // Create a new account
    @PostMapping
    public AccountDTO create(@RequestBody AccountDTO accDTO) {
        // Convert DTO to entity inside service
        return service.createAccount(accDTO.toEntity());
    }

    // Deposit money
    @PostMapping("/deposit")
    public AccountDTO deposit(@RequestParam Long id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    // Withdraw money
    @PostMapping("/withdraw")
    public AccountDTO withdraw(@RequestParam Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }

    // Transfer money between accounts
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromId,
                           @RequestParam Long toId,
                           @RequestParam double amount) {
        service.transfer(fromId, toId, amount);
        return "Transfer Successful";
    }

    // Get account details
    @GetMapping("/{id}")
    public AccountDTO getAccount(@PathVariable Long id) {
        return service.getAccount(id);
    }
}
