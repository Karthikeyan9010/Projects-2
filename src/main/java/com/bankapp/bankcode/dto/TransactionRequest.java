package com.bankapp.bankcode.dto;


import lombok.Data;

@Data
public class TransactionRequest {
    private Long accountId;
    private double amount;
}