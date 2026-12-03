package com.banking.transaction;

import java.time.LocalDateTime;

public class Transaction {

    private int transactionId;
    private int accountNumber;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    public Transaction(int transactionId,
                       int accountNumber,
                       String transactionType,
                       double amount) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = LocalDateTime.now();
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
               "\nAccount Number: " + accountNumber +
               "\nTransaction Type: " + transactionType +
               "\nAmount: " + amount +
               "\nTransaction Date: " + transactionDate;
    }
}