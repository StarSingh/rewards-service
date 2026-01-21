package com.example.rewards.service;


import com.example.rewards.model.Transaction;
import com.example.rewards.model.RewardsResponse;

import java.util.List;

public interface RewardsService {


    List<RewardsResponse> calculateRewards(List<Transaction> transactions);

    int calculateRewardPts(double amount);

}