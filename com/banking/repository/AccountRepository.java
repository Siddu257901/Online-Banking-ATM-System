package com.banking.repository;

import com.banking.account.Account;
import java.util.*;

public class AccountRepository<T extends Account> {

    private Map<Integer, T> accounts = new HashMap<>();

    public void addAccount(T account) {

        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException(
                "Account already exists"
            );
        }

        accounts.put(account.getAccountNumber(), account);
    }

    public T findAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public T deleteAccount(int accountNumber) {
        return accounts.remove(accountNumber);
    }

    public List<T> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public String displayAccounts() {

        List<T> list = getAllAccounts();

        Collections.sort(list);

        StringBuilder result = new StringBuilder();

        for (T account : list) {
            result.append(account.displayAccountDetails());
            result.append("\n--------------------\n");
        }

        return result.toString();
    }
}