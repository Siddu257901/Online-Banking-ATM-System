package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(int accountNumber,
                          String accountHolder,
                          double balance,
                          double overdraftLimit) {

        super(accountNumber, accountHolder, balance);

        if (!Double.isFinite(overdraftLimit) || overdraftLimit < 0) {
            throw new IllegalArgumentException("Invalid overdraft limit");
        }

        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        validateAmount(amount);

        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientBalanceException(
                "Overdraft limit exceeded"
            );
        }

        deductBalance(amount);
    }
}