package com.banking.transaction;

import com.banking.exception.InsufficientBalanceException;

public interface TransactionOperations {

    void deposit(double amount);

    void withdraw(double amount)
            throws InsufficientBalanceException;
}