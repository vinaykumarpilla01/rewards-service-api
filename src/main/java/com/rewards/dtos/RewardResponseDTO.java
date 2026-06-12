package com.rewards.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RewardResponseDTO {
    /* Rewards DTO*/

    private long customerId;
    private Map<String, Integer> monthlyPoints;
    private long totalPoints;

}
