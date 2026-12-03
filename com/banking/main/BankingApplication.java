package com.banking.main;

import com.banking.account.*;
import com.banking.customer.Customer;
import com.banking.repository.AccountRepository;
import com.banking.service.*;
import com.banking.transaction.Transaction;
import com.banking.exception.*;
import com.banking.util.TransactionReport;

import java.util.*;
import java.io.IOException;

public class BankingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountRepository<Account> repository =
            new AccountRepository<>();

        TransactionService transactionService =
            new TransactionService();

        AccountService accountService =
            new AccountService(repository, transactionService);

        TransactionReport report = new TransactionReport();

        List<Customer> customers = new ArrayList<>();

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println(" ONLINE BANKING AND ATM SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Bank Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transfer Money");
            System.out.println("7. Display All Accounts");
            System.out.println("8. Transaction History");
            System.out.println("9. Sort Transactions by Amount");
            System.out.println("10. Generate Transaction Report");
            System.out.println("11. Display All Customers");
            System.out.println("12. Account Transaction History");
            System.out.println("13. Calculate Savings Interest");
            System.out.println("14. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1: {
                        System.out.print("Enter Customer ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        boolean exists = false;

                        for (Customer customer : customers) {
                            if (customer.getCustomerId() == id) {
                                exists = true;
                                break;
                            }
                        }

                        if (exists) {
                            System.out.println("Customer already exists");
                            break;
                        }

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        Customer customer =
                            new Customer(id, name, email, phone);

                        customers.add(customer);

                        System.out.println(
                            "Customer created successfully"
                        );

                        break;
                    }

                    case 2: {
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();

                        Customer selectedCustomer = null;

                        for (Customer customer : customers) {
                            if (customer.getCustomerId() == customerId) {
                                selectedCustomer = customer;
                                break;
                            }
                        }

                        if (selectedCustomer == null) {
                            System.out.println("Customer not found");
                            break;
                        }

                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        System.out.print("Enter Opening Balance: ");
                        double balance = sc.nextDouble();

                        System.out.println("1. Savings Account");
                        System.out.println("2. Current Account");
                        System.out.println("3. Salary Account");

                        System.out.print("Select Account Type: ");
                        int type = sc.nextInt();

                        Account account;

                        String name = selectedCustomer.getName();

                        if (type == 1) {

                            account = new SavingsAccount(
                                accountNumber, name,
                                balance, 500, 4
                            );

                        } else if (type == 2) {

                            account = new CurrentAccount(
                                accountNumber, name,
                                balance, 10000
                            );

                        } else if (type == 3) {

                            account = new SalaryAccount(
                                accountNumber, name, balance
                            );

                        } else {

                            System.out.println("Invalid account type");
                            break;
                        }

                        accountService.createAccount(account);

                        System.out.println(
                            "Account created successfully"
                        );

                        break;
                    }

                    case 3: {
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double amount = sc.nextDouble();

                        double balance = accountService.deposit(
                            accountNumber, amount
                        );

                        System.out.println("Deposit successful");
                        System.out.println("Updated Balance: " + balance);

                        break;
                    }

                    case 4: {
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        System.out.print("Enter Withdrawal Amount: ");
                        double amount = sc.nextDouble();

                        double balance = accountService.withdraw(
                            accountNumber, amount
                        );

                        System.out.println("Withdrawal successful");
                        System.out.println("Updated Balance: " + balance);

                        break;
                    }

                    case 5: {
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        System.out.println("Available Balance: " +
                            accountService.checkBalance(accountNumber)
                        );

                        break;
                    }

                    case 6: {
                        System.out.print("Enter Sender Account Number: ");
                        int sender = sc.nextInt();

                        System.out.print("Enter Receiver Account Number: ");
                        int receiver = sc.nextInt();

                        System.out.print("Enter Transfer Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Remarks: ");
                        String remarks = sc.nextLine();

                        System.out.println(
                            accountService.transfer(
                                sender, receiver, amount, remarks
                            )
                        );

                        break;
                    }

                    case 7: {
                        System.out.println("\nAll Bank Accounts:");

                        System.out.println(
                            accountService.displayAccounts()
                        );

                        break;
                    }

                    case 8: {
                        System.out.println("\nTransaction History:");

                        System.out.println(
                            transactionService.displayTransactions()
                        );

                        break;
                    }

                    case 9: {
                        System.out.println("\nSorted Transactions:");

                        for (Transaction transaction :
                                transactionService.sortByAmount()) {

                            System.out.println(transaction);
                            System.out.println("--------------------");
                        }

                        break;
                    }

                    case 10: {
                        System.out.println(
                            report.generateReport(
                                transactionService.getTransactions()
                            )
                        );

                        break;
                    }

                    case 11: {
                        System.out.println("\nAll Customers:");

                        for (Customer customer : customers) {

                            System.out.println(
                                customer.displayCustomerDetails()
                            );

                            System.out.println("--------------------");
                        }

                        break;
                    }

                    case 12: {
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        accountService.findAccount(accountNumber);

                        System.out.println(
                            transactionService.displayTransactions(
                                accountNumber
                            )
                        );

                        break;
                    }

                    case 13: {
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        Account account =
                            accountService.findAccount(accountNumber);

                        if (account instanceof SavingsAccount) {

                            SavingsAccount savings =
                                (SavingsAccount) account;

                            System.out.println("Annual Interest: " +
                                savings.calculateInterest()
                            );

                        } else {

                            System.out.println(
                                "Interest calculation is available " +
                                "only for savings accounts"
                            );
                        }

                        break;
                    }

                    case 14: {
                        System.out.println(
                            "Thank you for using our Banking System!"
                        );

                        break;
                    }

                    default: {
                        System.out.println("Invalid choice");
                    }
                }

            } catch (InvalidAccountException |
                     InsufficientBalanceException |
                     IllegalArgumentException |
                     IOException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input");
                sc.nextLine();
            }

        } while (choice != 14);

        sc.close();
    }
}