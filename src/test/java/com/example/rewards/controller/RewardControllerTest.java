package com.example.rewards.controller;


import com.example.rewards.model.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RewardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void calculateRewards_success() throws Exception {

        List<Transaction> transactions = List.of(
                new Transaction("C1", 120, LocalDate.of(2024, 1, 10)),
                new Transaction("C1", 90, LocalDate.of(2024, 2, 15)),
                new Transaction("C2", 130, LocalDate.of(2024, 1, 20))
        );

        mockMvc.perform(post("/api/rewards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactions)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customerId").exists())
                .andExpect(jsonPath("$[0].totalPoints").exists());
    }

    @Test
    void calculateRewards_negativeAmount_shouldFail() throws Exception {

        List<Transaction> transactions = List.of(
                new Transaction("C1", -10, LocalDate.now())
        );

        mockMvc.perform(post("/api/rewards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactions)))
                .andExpect(status().isBadRequest());
    }
}
