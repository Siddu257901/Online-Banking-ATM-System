package com.banking.service;

import com.banking.account.Account;
import com.banking.repository.AccountRepository;
import com.banking.transaction.Transaction;
import com.banking.exception.*;

public class AccountService {

    private AccountRepository<Account> repository;
    private TransactionService transactionService;

    public AccountService(
            AccountRepository<Account> repository,
            TransactionService transactionService) {

        this.repository = repository;
        this.transactionService = transactionService;
    }

    public void createAccount(Account account) {
        repository.addAccount(account);
    }

    public Account findAccount(int accountNumber)
            throws InvalidAccountException {

        Account account = repository.findAccount(accountNumber);

        if (account == null) {
            throw new InvalidAccountException(
                "Account not found"
            );
        }

        return account;
    }

    public double deposit(int accountNumber, double amount)
            throws InvalidAccountException {

        Account account = findAccount(accountNumber);

        account.deposit(amount);

        recordTransaction(accountNumber, "DEPOSIT", amount);

        return account.getBalance();
    }

    public double withdraw(int accountNumber, double amount)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);

        recordTransaction(accountNumber, "WITHDRAWAL", amount);

        return account.getBalance();
    }

    public double checkBalance(int accountNumber)
            throws InvalidAccountException {

        return findAccount(accountNumber).getBalance();
    }

    public String transfer(int fromAccount, int toAccount,
                           double amount)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        return transfer(fromAccount, toAccount, amount,
                        "Fund Transfer");
    }

    public String transfer(int fromAccount, int toAccount,
                           double amount, String remarks)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        Account sender = findAccount(fromAccount);
        Account receiver = findAccount(toAccount);

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException(
                "Cannot transfer to the same account"
            );
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (!Double.isFinite(receiver.getBalance() + amount)) {
            throw new IllegalArgumentException(
                "Receiver balance limit exceeded"
            );
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        recordTransaction(fromAccount, "TRANSFER OUT", amount);
        recordTransaction(toAccount, "TRANSFER IN", amount);

        return "Transfer successful" +
               "\nAmount: " + amount +
               "\nRemarks: " + remarks +
               "\nRemaining balance: " + sender.getBalance();
    }

    private void recordTransaction(int accountNumber,
                                   String type,
                                   double amount) {

        Transaction transaction = new Transaction(
            transactionService.generateTransactionId(),
            accountNumber,
            type,
            amount
        );

        transactionService.addTransaction(transaction);
    }

    public String displayAccounts() {
        return repository.displayAccounts();
    }
}