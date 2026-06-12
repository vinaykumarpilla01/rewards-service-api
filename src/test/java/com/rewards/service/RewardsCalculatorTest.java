package com.rewards.service;

import com.rewards.services.RewardsCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link RewardsCalculator}.
 */
public class RewardsCalculatorTest {

    private final RewardsCalculator rewardsCalculator = new RewardsCalculator();

    @Test
    @DisplayName("calculateRewards returns 0 for null, zero and <=50 amounts")
    void testCalculateRewards_null_and_small() {
        assertEquals(0, rewardsCalculator.calculateRewards(null));
        assertEquals(0, rewardsCalculator.calculateRewards(BigDecimal.ZERO));
        assertEquals(0, rewardsCalculator.calculateRewards(new BigDecimal("50")));
    }

    @Test
    @DisplayName("calculateRewards returns correct points for amounts between 50 and 100")
    void testCalculateRewards_between50And100() {
        assertEquals(25, rewardsCalculator.calculateRewards(new BigDecimal("75")));
    }

    @Test
    @DisplayName("calculateRewards returns correct points for amounts above 100")
    void testCalculateRewards_above100() {
        assertEquals(150, rewardsCalculator.calculateRewards(new BigDecimal("150")));
        assertEquals(50, rewardsCalculator.calculateRewards(new BigDecimal("100")));
    }

    @Test
    @DisplayName("calculateRewards handles negative amounts gracefully")
    void testCalculateRewards_negative() {
        assertEquals(0, rewardsCalculator.calculateRewards(new BigDecimal("-10")));
    }
}

