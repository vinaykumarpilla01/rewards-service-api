package com.rewards.services.implementations;

import com.rewards.dtos.RewardResponseDTO;
import com.rewards.entities.Customer;
import com.rewards.entities.RewardTransaction;
import com.rewards.exceptions.CustomerNotFoundException;
import com.rewards.repositories.CustomerRepository;
import com.rewards.repositories.RewardsTransactionRepository;
import com.rewards.services.RewardsCalculator;
import com.rewards.services.serviceImpl.RewardsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link RewardsServiceImpl}.
 * <p>
 * Tests cover edge cases and typical flows:
 * - customer not found
 * - customer with no transactions
 * - customer with multiple transactions (same month)
 * - calculating rewards for all customers when none / some exist
 */
@ExtendWith(MockitoExtension.class)
public class RewardsServiceImplTest {

    // use the real calculator because the implementation calls it twice and
    // behaviour is important to assert (no need to mock)
    private final RewardsCalculator rewardsCalculator = new RewardsCalculator();
    @Mock
    private RewardsTransactionRepository rewardsTransactionRepository;
    @Mock
    private CustomerRepository customerRepository;
    private RewardsServiceImpl rewardsService;

    @BeforeEach
    void setUp() {
        // monthsToConsider = 3 (default behaviour in production)
        rewardsService = new RewardsServiceImpl(3, rewardsCalculator, rewardsTransactionRepository, customerRepository);
    }

    @Test
    @DisplayName("calculateRewardsForOneCustomer - throws when customer not found")
    void testCalculateRewardsForOneCustomer_CustomerNotFound() {
        Long customerId = 1L;
        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class, () -> rewardsService.calculateRewardsForOneCustomer(customerId));

        verify(customerRepository).findById(customerId);
        verifyNoMoreInteractions(rewardsTransactionRepository);
    }

    @Test
    @DisplayName("calculateRewardsForOneCustomer - returns empty points when no transactions")
    void testCalculateRewardsForOneCustomer_NoTransactions() {
        Long customerId = 2L;
        Customer customer = new Customer();
        customer.setId(customerId);
        customer.setName("Alice");

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(rewardsTransactionRepository.findByCustomerIdAndTransactionDateBetween(eq(customerId), any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());

        RewardResponseDTO response = rewardsService.calculateRewardsForOneCustomer(customerId);

        assertNotNull(response);
        assertEquals(customerId, response.getCustomerId());
        assertTrue(response.getMonthlyPoints().isEmpty(), "monthlyPoints should be empty when no transactions");
        assertEquals(0, response.getTotalPoints());
    }

    @Test
    @DisplayName("calculateRewardsForOneCustomer - aggregates multiple transactions in same month correctly")
    void testCalculateRewardsForOneCustomer_WithTransactions() {
        Long customerId = 3L;
        Customer customer = new Customer();
        customer.setId(customerId);
        customer.setName("Bob");

        // create two transactions in the same month
        RewardTransaction t1 = new RewardTransaction();
        t1.setId(10L);
        t1.setCustomer(customer);
        t1.setAmount(BigDecimal.valueOf(120)); // rewardsCalculator -> 90
        t1.setTransactionDate(LocalDate.now().minusMonths(1));

        RewardTransaction t2 = new RewardTransaction();
        t2.setId(11L);
        t2.setCustomer(customer);
        t2.setAmount(BigDecimal.valueOf(80)); // rewardsCalculator -> 30
        t2.setTransactionDate(LocalDate.now().minusMonths(1));

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(rewardsTransactionRepository.findByCustomerIdAndTransactionDateBetween(eq(customerId), any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(Arrays.asList(t1, t2));

        RewardResponseDTO response = rewardsService.calculateRewardsForOneCustomer(customerId);

        // monthlySpending: sum of rewards for transactions = 90 + 30 = 120
        // monthlyPoints: calculateRewards(BigDecimal.valueOf(120)) -> 90 (because >100 => (20*2)+50)
        assertNotNull(response);
        assertEquals(customerId, response.getCustomerId());
        assertFalse(response.getMonthlyPoints().isEmpty());
        // there should be one month key (the month name)
        assertEquals(1, response.getMonthlyPoints().size());
        int points = response.getMonthlyPoints().values().iterator().next();
        assertEquals(90, points, "monthly points computed from aggregated transaction rewards should match");
        assertEquals(90, response.getTotalPoints());
    }

    @Test
    @DisplayName("calculateRewardsForAllCustomers - returns empty when no customers")
    void testCalculateRewardsForAllCustomers_NoCustomers() {
        when(customerRepository.findAll()).thenReturn(Collections.emptyList());

        List<RewardResponseDTO> list = rewardsService.calculateRewardsForAllCustomers();

        assertNotNull(list);
        assertTrue(list.isEmpty());
    }

    @Test
    @DisplayName("calculateRewardsForAllCustomers - delegates to calculateRewardsForOneCustomer for each customer")
    void testCalculateRewardsForAllCustomers_WithCustomers() {
        // For this test we will reuse the previous scenario by wiring the repository
        // responses so calculateRewardsForOneCustomer produces a non-empty result.
        Long customerId = 4L;
        Customer customer = new Customer();
        customer.setId(customerId);
        customer.setName("Cathy");

        RewardTransaction t = new RewardTransaction();
        t.setId(20L);
        t.setCustomer(customer);
        t.setAmount(BigDecimal.valueOf(120));
        t.setTransactionDate(LocalDate.now());

        when(customerRepository.findAll()).thenReturn(Arrays.asList(customer));
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(rewardsTransactionRepository.findByCustomerIdAndTransactionDateBetween(eq(customerId), any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(Arrays.asList(t));

        List<RewardResponseDTO> results = rewardsService.calculateRewardsForAllCustomers();

        assertNotNull(results);
        assertEquals(1, results.size());
        RewardResponseDTO r = results.get(0);
        assertEquals(customerId, r.getCustomerId());
    }

}
