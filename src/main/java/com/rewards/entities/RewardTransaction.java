package com.rewards.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/* RewardTransaction entity representing a transaction made by a customer in the rewards system.
 */


@Entity
@Table(name = "reward_transactions")
@Data
public class RewardTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Transaction amount cannot be null")
    @Positive(message = "Transaction amount must be positive")
    private BigDecimal amount;
    @NotNull(message = "Transaction date cannot be null")
    private LocalDate transactionDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @NotNull(message = "Customer cannot be null")
    private Customer customer;

}
