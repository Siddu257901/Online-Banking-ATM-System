package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SalaryAccount extends Account {

    public SalaryAccount(int accountNumber,
                         String accountHolder,
                         double balance) {

        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        validateAmount(amount);

        if (amount > getBalance()) {
            throw new InsufficientBalanceException(
                "Insufficient balance"
            );
        }

        deductBalance(amount);
    }
}