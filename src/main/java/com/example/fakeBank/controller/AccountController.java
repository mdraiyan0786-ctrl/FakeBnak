package com.example.fakeBank.controller;
import com.example.fakeBank.dto.*;
import com.example.fakeBank.entity.Transaction;
import com.example.fakeBank.repository.TransactionRepository;
import com.example.fakeBank.service.AccountService;
import com.example.fakeBank.service.TransactionService;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @Autowired
    private TransactionRepository transactionRepo; // ✅ FIX

    // CREATE ACCOUNT
    @PostMapping
    public AccountResponseDTO create(@RequestBody AccountRequestDTO dto) {
        return service.createAccount(dto);
    }

    // DEPOSIT
    @PostMapping("/deposit")
    public AccountResponseDTO deposit(@RequestBody TransactionDTO dto) {
        return service.deposit(dto.getAccountId(), dto.getAmount());
    }

    // WITHDRAW
    @PostMapping("/withdraw")
    public AccountResponseDTO withdraw(@RequestBody TransactionDTO dto) {
        return service.withdraw(dto.getAccountId(), dto.getAmount());
    }

    // TRANSFER
    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferDTO dto) {
        service.transfer(dto.getFromId(), dto.getToId(), dto.getAmount());
        return "Transfer Successful";
    }

    // GET ACCOUNT
    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable Long id) {
        return service.getAccount(id);
    }

    @GetMapping("/transactions/{accountId}")
    public List<TransactionDTO> getTransactions(@PathVariable Long accountId) {

        List<Transaction> list =
                transactionRepo.findByFromAccountIdOrToAccountId(accountId, accountId);

        return list.stream()
                .map(TransactionDTO::new)
                .toList();
    }
}
