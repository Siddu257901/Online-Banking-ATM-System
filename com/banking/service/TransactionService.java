package com.banking.service;

import com.banking.transaction.Transaction;
import java.util.*;

public class TransactionService {

    private List<Transaction> transactions = new ArrayList<>();

    private Queue<Transaction> pendingTransactions = new LinkedList<>();

    private Set<Integer> transactionIds = new HashSet<>();

    private int nextId = 1;

    public int generateTransactionId() {
        return nextId++;
    }

    public void addTransaction(Transaction transaction) {

        if (!transactionIds.add(transaction.getTransactionId())) {
            throw new IllegalArgumentException(
                "Duplicate transaction ID"
            );
        }

        transactions.add(transaction);
    }

    public void addPendingTransaction(Transaction transaction) {
        pendingTransactions.offer(transaction);
    }

    public String processTransactions() {

        int count = 0;

        while (!pendingTransactions.isEmpty()) {

            Transaction transaction = pendingTransactions.peek();

            addTransaction(transaction);

            pendingTransactions.poll();

            count++;
        }

        return count + " transactions processed successfully";
    }

    public String displayTransactions() {

        StringBuilder result = new StringBuilder();

        for (Transaction transaction : transactions) {
            result.append(transaction);
            result.append("\n--------------------\n");
        }

        return result.toString();
    }

    public String displayTransactions(int accountNumber) {

        StringBuilder result = new StringBuilder();

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber() == accountNumber) {
                result.append(transaction);
                result.append("\n--------------------\n");
            }
        }

        return result.toString();
    }

    public List<Transaction> sortByAmount() {

        List<Transaction> sorted = new ArrayList<>(transactions);

        sorted.sort(
            Comparator.comparingDouble(Transaction::getAmount)
        );

        return sorted;
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }
}