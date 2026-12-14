
package com.codomax.bank;

import java.time.LocalDateTime;

public class Transaction {

    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    // Constructor
    public Transaction(String transactionType, double amount) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = LocalDateTime.now();
    }

    // Getter methods
    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    // Display transaction details
    public void displayTransaction() {
        System.out.println("Transaction Type: " + transactionType);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + transactionDate);
        System.out.println("-------------------------");
    }
}
