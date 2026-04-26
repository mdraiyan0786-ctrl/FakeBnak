package com.example.fakeBank.mapper;

import com.example.fakeBank.dto.AccountRequestDTO;
import com.example.fakeBank.dto.AccountResponseDTO;
import com.example.fakeBank.entity.Account;

public class AccountMapper {
    public static Account toEntity(AccountRequestDTO dto) {
        Account acc = new Account();
        acc.setName(dto.getName());
        acc.setBalance(0.0); // default
        return acc;
    }

    public static AccountResponseDTO toDTO(Account acc) {
        return new AccountResponseDTO(
                acc.getId(),
                acc.getName(),
                acc.getBalance()
        );
    }
}
