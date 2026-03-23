package com.bankapp.bankcode.service;

import java.util.List;

import com.bankapp.bankcode.entity.Account;

public interface AccountService {
    Account createAccount(Long userId);
    Account getAccount(Long id);
    List<Account> getAllAccounts();
}