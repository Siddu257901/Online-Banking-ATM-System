package com.banking.util;

import com.banking.transaction.Transaction;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TransactionReport {

    public String generateReport(
            List<? extends Transaction> transactions)
            throws IOException {

        try (FileWriter writer =
                 new FileWriter("TransactionReport.txt")) {

            writer.write("BANKING TRANSACTION REPORT\n");
            writer.write("============================\n\n");

            for (Transaction transaction : transactions) {

                writer.write(transaction.toString());
                writer.write("\n--------------------\n");
            }

            writer.write("\nTotal Transactions: " +
                         transactions.size());
        }

        return "Transaction report generated successfully";
    }
}