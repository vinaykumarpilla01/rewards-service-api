package com.rewards.services.serviceImpl;

import com.rewards.dtos.RewardResponseDTO;
import com.rewards.entities.Customer;
import com.rewards.entities.RewardTransaction;
import com.rewards.exceptions.CustomerNotFoundException;
import com.rewards.repositories.CustomerRepository;
import com.rewards.repositories.RewardsTransactionRepository;
import com.rewards.services.RewardsCalculator;
import com.rewards.services.RewardsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
//initialize months to consider from yaml file

public class RewardsServiceImpl implements RewardsService {

    /*
     * This variable is used to specify the number of months to consider for
     * calculating the rewards. It is set to 3 by default, but it can be changed if
     * needed.
     */
    private final int monthsToConsider;
    private final RewardsCalculator rewardsCalculator;
    private final RewardsTransactionRepository rewardsTransactionRepository;
    private final CustomerRepository customerRepository;

    public RewardsServiceImpl(@Value("${rewards.monthsToConsider:3}") int monthsToConsider,
                              RewardsCalculator rewardsCalculator, RewardsTransactionRepository rewardsTransactionRepository,
                              CustomerRepository customerRepository) {
        this.monthsToConsider = monthsToConsider;
        this.rewardsCalculator = rewardsCalculator;
        this.rewardsTransactionRepository = rewardsTransactionRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public RewardResponseDTO calculateRewardsForOneCustomer(Long customerId) {
        /*
         * This method is used to calculate the rewards for a single customer. It takes
         * the customerId as a parameter and returns a RewardResponseDTO object. The
         * method first checks if the customer exists in the database. If the customer
         * does not exist, it throws a ResourceNotFoundException. If the customer
         * exists, it retrieves all the transactions for that customer and calculates
         * the total amount spent by the customer. Then it uses the RewardsCalculator to
         * calculate the rewards points based on the total amount spent and returns a
         * RewardResponseDTO object containing the customerId, totalAmountSpent and
         * rewardsPoints.
         */
        customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer with id " + customerId + " not found"));

        LocalDate startDate = LocalDate.now().minusMonths(monthsToConsider);
        LocalDate endDate = LocalDate.now();

        List<RewardTransaction> transactions = rewardsTransactionRepository
                .findByCustomerIdAndTransactionDateBetween(customerId, startDate, endDate);

        if (transactions.isEmpty()) {
            return new RewardResponseDTO(customerId, Map.<String, Integer>of(), 0);
        }

        // Sum amounts per month (label = "MONTH YEAR")
        Map<String, Integer> monthlyPoints = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getTransactionDate().getMonth().toString(),
                        Collectors.summingInt(x -> rewardsCalculator.calculateRewards(x.getAmount()))));

        // Convert monthly spending amounts to monthly reward points using
	/*	// RewardsCalculator
		Map<String, Integer> monthlyPoints = monthlyPoints.entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey,
						e -> (int) Math.round(rewardsCalculator.calculateRewards(BigDecimal.valueOf(e.getValue())))));
*/
        long totalPoints = monthlyPoints.values().stream().mapToLong(Integer::longValue).sum();

        return new RewardResponseDTO(customerId, monthlyPoints, totalPoints);
    }

    @Override
    public List<RewardResponseDTO> calculateRewardsForAllCustomers() {
        // Get all customers and compute rewards for each for last use monthsToConsider months

        List<Customer> customers = customerRepository.findAll();
        if (customers.isEmpty()) {
            return Collections.emptyList();
        }
        return customers.stream().map(c -> calculateRewardsForOneCustomer(c.getId())).collect(Collectors.toList());
    }

}
