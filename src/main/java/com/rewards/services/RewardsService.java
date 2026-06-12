package com.rewards.services;

import com.rewards.dtos.RewardResponseDTO;

import java.util.List;

public interface RewardsService {

    /* * This interface is used to define the methods that will be implemented by the RewardsServiceImpl class.
     *  It contains two methods, one for calculating the rewards for a single customer
     *   and another for calculating the rewards for all customers. */

    RewardResponseDTO calculateRewardsForOneCustomer(Long customerId);

    List<RewardResponseDTO> calculateRewardsForAllCustomers();


}

