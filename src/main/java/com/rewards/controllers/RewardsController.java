package com.rewards.controllers;

import com.rewards.dtos.RewardResponseDTO;
import com.rewards.services.RewardsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@RequiredArgsConstructor
@Tag(name = "Rewards", description = "APIs for calculating and retrieving customer reward points")
public class RewardsController {

    private final RewardsService rewardService;

    // This controller has two endpoints: one for fetching rewards for a single
    // customer and another for fetching rewards for all customers. The controller
    // uses the RewardsService to perform the business logic and returns the results
    // in the form of RewardResponseDTO objects.

    @Operation(
            summary = "Get rewards for a single customer",
            description = "Calculates and returns the reward points for a specific customer based on their transaction history"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Rewards calculated successfully",
                    content = @Content(schema = @Schema(implementation = RewardResponseDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Customer not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })

    @GetMapping("/{customerId}")
    public ResponseEntity<RewardResponseDTO> getRewardsOfOneCUstomer(@PathVariable Long customerId) {
        RewardResponseDTO rewardResponse = rewardService.calculateRewardsForOneCustomer(customerId);
        return ResponseEntity.ok(rewardResponse);
    }

    // This endpoint is used to fetch the rewards for all customers for the
    // specified number of months. It calls the calculateRewardsForAllCustomers
    // method of the RewardsService and returns a list of RewardResponseDTO objects
    // containing the rewards information for all customers.

    @Operation(
            summary = "Get rewards for all customers",
            description = "Calculates and returns reward points for all customers based on their transaction history"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Rewards for all customers retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = RewardResponseDTO.class)))
            ),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })

    @GetMapping("/all")
    public ResponseEntity<List<RewardResponseDTO>> getAllRewardsOfAll() {
        List<RewardResponseDTO> rewardResponses = rewardService.calculateRewardsForAllCustomers();
        return ResponseEntity.ok(rewardResponses);
    }

}
