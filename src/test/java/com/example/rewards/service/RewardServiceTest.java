package com.example.rewards.service;

import com.example.rewards.exception.InvalidTransactionException;
import com.example.rewards.model.RewardsResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionsRepository;
import com.example.rewards.serviceimpl.RewardsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class RewardServiceTest {

    @Mock
    private TransactionsRepository transactionsRepository;

    @InjectMocks
    private RewardsServiceImpl rewardsService;

    private List<Transaction> sampleTransactions;

    @BeforeEach
    void setUp() {
        sampleTransactions = List.of(
                new Transaction("C1", 120, LocalDate.of(2024, 1, 10)),
                new Transaction("C1", 90, LocalDate.of(2024, 2, 15)),
                new Transaction("C2", 200, LocalDate.of(2024, 1, 20))
        );
    }

    @Test
    void shouldCalculateRewardsForSingleCustomer() {
        when(transactionsRepository.findByCustomerId("C1"))
                .thenReturn(sampleTransactions.stream()
                        .filter(t -> t.getCustomerId().equals("C1"))
                        .toList());

        List<RewardsResponse> response =
                rewardsService.calculateRewardsByCustomer("C1");

        assertEquals(1, response.size());
        assertEquals("C1", response.get(0).getCustomerId());
        assertEquals(130, response.get(0).getTotalPoints());
    }

    @Test
    void shouldCalculateRewardsForAllCustomers() {
        when(transactionsRepository.findAll()).thenReturn(sampleTransactions);

        List<RewardsResponse> response =
                rewardsService.calculateRewardsForAllCustomers();

        assertEquals(2, response.size());
    }

    @Test
    void shouldThrowExceptionForNegativeAmount() {
        assertThrows(
                InvalidTransactionException.class,
                () -> rewardsService.calculateRewardPts(-50)
        );
    }

    @Test
    void shouldCalculatePointsCorrectlyAbove100() {
        int points = rewardsService.calculateRewardPts(120);
        assertEquals(90, points);
    }

    @Test
    void shouldCalculatePointsCorrectlyBetween50And100() {
        int points = rewardsService.calculateRewardPts(80);
        assertEquals(30, points);
    }

    @Test
    void shouldReturnZeroPointsForAmountBelow50() {
        int points = rewardsService.calculateRewardPts(40);
        assertEquals(0, points);
    }
}
