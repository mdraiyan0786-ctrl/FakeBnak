package com.example.fakeBank.service;
//package com.example.fakeBank.service;

import com.example.fakeBank.entity.Transaction;
import com.example.fakeBank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Page<Transaction> getTransactions(Long accountId,
                                             LocalDateTime startDate,
                                             LocalDateTime endDate,
                                             Pageable pageable) {

        return transactionRepository.findTransactions(
                accountId, startDate, endDate, pageable
        );
    }
}


