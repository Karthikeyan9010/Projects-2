package com.bankapp.bankcode.serviceImpl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankapp.bankcode.entity.Account;
import com.bankapp.bankcode.entity.User;
import com.bankapp.bankcode.repository.AccountRepository;
import com.bankapp.bankcode.repository.UserRepository;
import com.bankapp.bankcode.service.AccountService;

import java.util.List;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private UserRepository userRepo;

    @Override
    public Account createAccount(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = new Account();
        account.setUser(user);
        account.setBalance(0.0);
        account.setAccountNumber(UUID.randomUUID().toString());

        return accountRepo.save(account);
    }

    @Override
    public Account getAccount(Long id) {
        return accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }
}