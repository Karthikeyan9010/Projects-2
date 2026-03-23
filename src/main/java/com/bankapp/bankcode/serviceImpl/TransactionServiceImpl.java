package com.bankapp.bankcode.serviceImpl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankapp.bankcode.entity.Account;
import com.bankapp.bankcode.entity.Transaction;
import com.bankapp.bankcode.repository.AccountRepository;
import com.bankapp.bankcode.repository.TransactionRepository;
import com.bankapp.bankcode.service.TransactionService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    @Override
    public Transaction deposit(Long accountId, double amount) {
        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        accountRepo.save(account);

        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setAmount(amount);
        tx.setType("DEPOSIT");
        tx.setDate(LocalDateTime.now());

        return transactionRepo.save(tx);
    }

    @Override
    public Transaction withdraw(Long accountId, double amount) {
        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepo.save(account);

        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setAmount(amount);
        tx.setType("WITHDRAW");
        tx.setDate(LocalDateTime.now());

        return transactionRepo.save(tx);
    }

    @Override
    public List<Transaction> getTransactions(Long accountId) {
        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return account.getTransactions(); // optional mapping if added
    }
    
    
    @Override
    public Transaction transfer(Long fromId, Long toId, double amount) {

        Account from = accountRepo.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account to = accountRepo.findById(toId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct
        from.setBalance(from.getBalance() - amount);
        accountRepo.save(from);

        // Add
        to.setBalance(to.getBalance() + amount);
        accountRepo.save(to);

        // Save transaction
        Transaction tx = new Transaction();
        tx.setAccount(from);
        tx.setAmount(amount);
        tx.setType("TRANSFER");
        tx.setDate(LocalDateTime.now());

        return transactionRepo.save(tx);
    }
    
    
    
    
    
    
}