package com.charter.rewards.controller;

import com.charter.rewards.model.RewardsResponse;
import com.charter.rewards.service.RewardsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RewardsController.class)
class RewardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private RewardsService rewardsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnRewardsForSingleCustomer() throws Exception {

        RewardsResponse response = new RewardsResponse(
                "C1",
                Map.of(
                        YearMonth.of(2024, 1), 90,
                        YearMonth.of(2024, 2), 40
                ),
                130
        );

        Mockito.when(rewardsService.calculateRewardsByCustomer("C1"))
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/rewards/C1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customerId").value("C1"))
                .andExpect(jsonPath("$[0].totalPoints").value(130))
                .andExpect(jsonPath("$[0].monthlyPoints['2024-01']").value(90))
                .andExpect(jsonPath("$[0].monthlyPoints['2024-02']").value(40));
    }

    @Test
    void shouldReturnRewardsForAllCustomers() throws Exception {

        RewardsResponse response1 = new RewardsResponse(
                "C1",
                Map.of(YearMonth.of(2024, 1), 90),
                90
        );

        RewardsResponse response2 = new RewardsResponse(
                "C2",
                Map.of(YearMonth.of(2024, 2), 40),
                40
        );

        Mockito.when(rewardsService.calculateRewardsForAllCustomers())
                .thenReturn(List.of(response1, response2));

        mockMvc.perform(get("/api/rewards")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].customerId").value("C1"))
                .andExpect(jsonPath("$[1].customerId").value("C2"));
    }
}