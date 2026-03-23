package com.bankapp.bankcode.service;


import java.util.List;

import com.bankapp.bankcode.entity.Transaction;

public interface TransactionService {
    Transaction deposit(Long accountId, double amount);
    Transaction withdraw(Long accountId, double amount);
    List<Transaction> getTransactions(Long accountId);
    
    Transaction transfer(Long fromAccountId, Long toAccountId, double amount);
    
    
    
}