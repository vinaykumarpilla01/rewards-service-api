package com.rewards.controllers;

import com.rewards.dtos.RewardResponseDTO;
import com.rewards.services.RewardsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Controller tests for `RewardsController` using MockMvc.
 * <p>
 * These tests ensure endpoints wire correctly to the service and produce
 * the expected JSON structure and HTTP status codes.
 */
@ExtendWith(MockitoExtension.class)
public class RewardsControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RewardsService rewardsService;

    @BeforeEach
    void setup() {
        // Create controller with mocked service and build standalone MockMvc
        RewardsController controller = new RewardsController(rewardsService);
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }


    /* Test cases:
     * - GET /api/rewards/{id} returns 200 and correct DTO for valid customer ID
     * - GET /api/rewards/{id} returns 404 for non-existent customer ID (handled by service)
     * - GET /api/rewards/all returns 200 and list of DTOs when customers exist
     * - GET /api/rewards/all returns 200 and empty list when no customers exist
     */
    @Test
    @DisplayName("GET /api/rewards/{id} returns reward DTO")
    void testGetRewardsOfOneCustomer() throws Exception {
        long customerId = 5L;
        RewardResponseDTO dto = new RewardResponseDTO(customerId, Map.of("JANUARY", 10), 10);

        when(rewardsService.calculateRewardsForOneCustomer(customerId)).thenReturn(dto);

        mockMvc.perform(get("/api/rewards/{id}", customerId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId").value((int) customerId))
                .andExpect(jsonPath("$.totalPoints").value(10));
    }

    /**
     * Test GET /api/rewards/all endpoint to ensure it returns a list of reward DTOs.
     * We mock the service to return a predefined list and verify the response structure.
     */

    @Test
    @DisplayName("GET /api/rewards/all returns list of reward DTOs")
    void testGetAllRewardsOfAll() throws Exception {
        RewardResponseDTO a = new RewardResponseDTO(1L, Map.of("MAY", 5), 5);
        RewardResponseDTO b = new RewardResponseDTO(2L, Map.of("MAY", 8), 8);

        when(rewardsService.calculateRewardsForAllCustomers()).thenReturn(List.of(a, b));

        mockMvc.perform(get("/api/rewards/all").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customerId").value(1))
                .andExpect(jsonPath("$[1].customerId").value(2));
    }

}
