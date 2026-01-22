package com.charter.rewards.service;


import com.charter.rewards.model.RewardsResponse;

import java.util.List;

public interface RewardsService {


        List<RewardsResponse> calculateRewardsByCustomer(String customerId);
        List<RewardsResponse> calculateRewardsForAllCustomers();

}