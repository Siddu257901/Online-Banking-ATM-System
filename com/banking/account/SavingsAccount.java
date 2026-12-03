package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(int accountNumber,
                          String accountHolder,
                          double balance,
                          double minimumBalance,
                          double interestRate) {

        super(accountNumber, accountHolder, balance);

        if (!Double.isFinite(minimumBalance)
                || minimumBalance < 0
                || balance < minimumBalance
                || interestRate < 0) {

            throw new IllegalArgumentException(
                "Invalid savings account details"
            );
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        validateAmount(amount);

        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException(
                "Minimum balance must be maintained"
            );
        }

        deductBalance(amount);
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }
}