package com.rewards.services;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class RewardsCalculator {

    /*
     * * This class is used to calculate the rewards for a customer. It contains a
     * method that takes the total amount spent by the customer and returns the
     * rewards points. The rewards points are calculated based on the following
     * rules: - For every dollar spent over $50, the customer receives 1 point. -
     * For every dollar spent over $100, the customer receives an additional 1 point
     * (total of 2 points per dollar). - If the total amount spent is less than or
     * equal to $50, the customer receives 0 points.
     */

    public int calculateRewards(BigDecimal amount) {
        int rewards = 0;
        if (amount == null || amount.compareTo(BigDecimal.valueOf(50)) <= 0) {
            return rewards;
        }
        if (amount.compareTo(BigDecimal.valueOf(100)) > 0) {
            rewards += amount.subtract(BigDecimal.valueOf(100)).multiply(BigDecimal.valueOf(2)).intValue();
            rewards += 50;
        } else {
            rewards += amount.subtract(BigDecimal.valueOf(50)).intValue();
        }

        return rewards;
    }

}
