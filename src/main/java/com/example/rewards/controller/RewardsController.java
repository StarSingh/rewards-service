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
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsService rewardService;

    public RewardsController(RewardsService rewardService) {
        this.rewardService = rewardService;
    }


    @PostMapping
    public List<RewardsResponse> calculateRewards(
            @RequestBody List<Transaction> transactions) {
        return rewardService.calculateRewards(transactions);
    }
}