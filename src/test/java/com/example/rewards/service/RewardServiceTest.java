package com.example.rewards.service;


    import com.example.rewards.exception.InvalidTransactionException;
    import com.example.rewards.serviceimpl.RewardsServiceImpl;
    import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    class RewardServiceTest {

        private final RewardsService rewardService = new RewardsServiceImpl();

        @Test
        void testAbove100() {
            assertEquals(90, rewardService.calculateRewardPts(120));
        }

        @Test
        void testBetween50And100() {
            assertEquals(30, rewardService.calculateRewardPts(80));
        }

        @Test
        void testBelow50() {
            assertEquals(0, rewardService.calculateRewardPts(40));
        }

        @Test
        void testNegativeAmount() {
            assertThrows(InvalidTransactionException.class,
                    () -> rewardService.calculateRewardPts(-5));
        }
    }

