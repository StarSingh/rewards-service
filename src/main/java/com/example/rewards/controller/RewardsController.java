package com.example.rewards.controller;


import org.springframework.web.bind.annotation.*;
import com.example.rewards.model.RewardsResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.service.RewardsService;
import java.util.List;

/**
 * REST Controller for rewards calculation.
 */
@RestController

public class RewardsController {

    private final RewardsService rewardService;

    public RewardsController(RewardsService rewardService) {
        this.rewardService = rewardService;
    }


    @GetMapping("/api/rewards/{customerId}")
    public List<RewardsResponse> getRewardsByCustomer(
            @PathVariable String customerId) {
        return rewardService.calculateRewardsByCustomer(customerId);
    }

    @GetMapping("/api/rewards")
    public List<RewardsResponse> getRewardsForAllCustomers() {
        return rewardService.calculateRewardsForAllCustomers();
    }
}