package com.banking.account;

import com.banking.transaction.TransactionOperations;
import com.banking.exception.InsufficientBalanceException;

public abstract class Account
        implements TransactionOperations, Comparable<Account> {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    public Account(int accountNumber, String accountHolder,
                   double balance) {

        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Invalid account number");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid opening balance");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
    }

    @Override
    public void deposit(double amount) {
        validateAmount(amount);

        if (!Double.isFinite(balance + amount)) {
            throw new IllegalArgumentException("Balance limit exceeded");
        }

        balance += amount;
    }

    protected void deductBalance(double amount) {
        balance -= amount;
    }

    @Override
    public abstract void withdraw(double amount)
            throws InsufficientBalanceException;

    @Override
    public int compareTo(Account other) {
        return Integer.compare(this.accountNumber,
                               other.accountNumber);
    }

    public String displayAccountDetails() {
        return "Account Type: " + getClass().getSimpleName() +
               "\nAccount Number: " + accountNumber +
               "\nAccount Holder: " + accountHolder +
               "\nBalance: Rs. " + balance;
    }
}