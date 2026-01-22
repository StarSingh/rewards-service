package com.example.rewards.serviceimpl;


import com.example.rewards.exception.InvalidTransactionException;
import com.example.rewards.model.RewardsResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionsRepository;
import com.example.rewards.service.RewardsService;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.*;


@Service
public class RewardsServiceImpl implements RewardsService {

    private final TransactionsRepository repository;

    public RewardsServiceImpl(TransactionsRepository repository) {
        this.repository = repository;
    }


    @Override
    public List<RewardsResponse> calculateRewardsByCustomer(String customerId) {
        List<Transaction> transactions = repository.findByCustomerId(customerId);
        return calculateRewards(transactions);
    }


    @Override
    public List<RewardsResponse> calculateRewardsForAllCustomers() {
        List<Transaction> transactions = repository.findAll();
        return calculateRewards(transactions);
    }


    private List<RewardsResponse> calculateRewards(List<Transaction> transactions) {

        Map<String, Map<YearMonth, Integer>> customerRewards = new HashMap<>();

        for (Transaction transaction : transactions) {
            YearMonth month = YearMonth.from(transaction.getTransactionDate());
            int points = calculateRewardPts(transaction.getAmount());

            customerRewards
                    .computeIfAbsent(transaction.getCustomerId(), k -> new HashMap<>())
                    .merge(month, points, Integer::sum);
        }

        List<RewardsResponse> responses = new ArrayList<>();

        customerRewards.forEach((customerId, monthlyData) -> {
            int totalPoints = monthlyData.values()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            responses.add(new RewardsResponse(customerId, monthlyData, totalPoints));
        });

        return responses;
    }

    /**
     * Reward calculation per transaction
     */
    public int calculateRewardPts(double amount) {

        if (amount < 0) {
            throw new InvalidTransactionException("Transaction amount cannot be negative");
        }

        int points = 0;

        if (amount > 100) {
            points += (amount - 100) * 2; // for 2 points above $100
            points += 50;                 //for  1 point for $50–$100
        } else if (amount > 50) {
            points += (amount - 50);      // for 1 point for $50–$100
        }

        return points;
    }
}
