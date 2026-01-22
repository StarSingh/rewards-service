package com.example.rewards.repository;

import com.example.rewards.model.Transaction;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class TransactionsRepository {

    private final List<Transaction> transactions = List.of(
            new Transaction("C1", 120, LocalDate.of(2024, 1, 10)),
            new Transaction("C1", 90, LocalDate.of(2024, 2, 15)),
            new Transaction("C2", 200, LocalDate.of(2024, 1, 20))
    );

    public List<Transaction> findByCustomerId(String customerId) {
        return transactions.stream()
                .filter(t -> t.getCustomerId().equals(customerId))
                .toList();
    }

    public List<Transaction> findAll() {
        return transactions;
    }
}