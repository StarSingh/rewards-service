package com.example.rewards.serviceimpl;


import com.example.rewards.service.RewardsService;
import org.springframework.stereotype.Service;
import com.example.rewards.exception.InvalidTransactionException;
import com.example.rewards.model.RewardsResponse;
import com.example.rewards.model.Transaction;

import java.time.YearMonth;
import java.util.*;

/**
 * Business logic for rewards calculation.
 */
@Service
public class RewardsServiceImpl implements RewardsService {


    @Override
    public List<RewardsResponse> calculateRewards(List<Transaction> transactions) {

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
            int total = monthlyData.values().stream().mapToInt(Integer::intValue).sum();
            responses.add(new RewardsResponse(customerId, monthlyData, total));
        });

        return responses;
    }


    public int calculateRewardPts(double amount) {

        if (amount < 0) {
            throw new InvalidTransactionException("Transaction amount cannot be negative");
        }
        int points = 0;
        if (amount > 100) {
            points += (amount - 100) * 2;
            points += 50;
        } else if (amount > 50) {
            points += (amount - 50);
        }
        return points;
    }

}