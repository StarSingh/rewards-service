package com.charter.rewards.model;

import java.time.LocalDate;

/**
 * Represents a customer transaction.
 */
public class Transaction {

    private String customerId;
    private double amount;
    private LocalDate transactionDate;

    public Transaction() {}

    public Transaction(String customerId, double amount, LocalDate transactionDate) {
        this.customerId = customerId;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}
