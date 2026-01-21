package com.example.rewards.model;

import java.time.YearMonth;
import java.util.Map;

/**
 * Response object holding reward points per month and total.
 */
public class RewardsResponse {

    private String customerId;
    private Map<YearMonth, Integer> monthlyPoints;
    private int totalPoints;

    public RewardsResponse(String customerId,
                          Map<YearMonth, Integer> monthlyPoints,
                          int totalPoints) {
        this.customerId = customerId;
        this.monthlyPoints = monthlyPoints;
        this.totalPoints = totalPoints;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Map<YearMonth, Integer> getMonthlyPoints() {
        return monthlyPoints;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}
