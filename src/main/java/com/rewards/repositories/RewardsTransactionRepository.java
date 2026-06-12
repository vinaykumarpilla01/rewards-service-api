package com.rewards.repositories;

import com.rewards.entities.RewardTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for RewardTransaction entity.
 */
@Repository
public interface RewardsTransactionRepository extends JpaRepository<RewardTransaction, Long> {

    /**
     * Finds reward transactions for a specific customer within a date range.
     *
     * @param customerId the ID of the customer
     * @param startDate  the start date of the transaction period
     * @param endDate    the end date of the transaction period
     * @return a list of RewardTransaction entities matching the criteria
     */
    public List<RewardTransaction> findByCustomerIdAndTransactionDateBetween(Long customerId, LocalDate startDate, LocalDate endDate);
}
