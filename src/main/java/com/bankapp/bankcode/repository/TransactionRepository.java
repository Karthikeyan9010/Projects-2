package com.bankapp.bankcode.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankapp.bankcode.entity.Transaction;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}