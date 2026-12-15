package com.ewaste.rewardsservice.controller;

import com.ewaste.rewardsservice.dto.RewardRequest;
import com.ewaste.rewardsservice.dto.RewardResponse;
import com.ewaste.rewardsservice.service.RewardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Section 1: Reward Claims
@RestController
@RequestMapping("/api/rewards")
@Tag(name = "Rewards", description = "Reward points for recycled devices")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @PostMapping
    @Operation(summary = "Give reward points for a recycled device")
    public ResponseEntity<RewardResponse> createReward(@Valid @RequestBody RewardRequest request) {
        RewardResponse created = rewardService.createReward(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one reward by id")
    public RewardResponse getReward(@PathVariable("id") Long id) {
        return rewardService.getRewardById(id);
    }

    @GetMapping
    @Operation(summary = "List rewards, optionally for one user")
    public List<RewardResponse> getRewards(
            @RequestParam(name = "userId", required = false) Long userId) {
        return rewardService.getRewards(userId);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a reward (points are recalculated)")
    public RewardResponse updateReward(@PathVariable("id") Long id,
                                       @Valid @RequestBody RewardRequest request) {
        return rewardService.updateReward(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a reward")
    public ResponseEntity<Void> deleteReward(@PathVariable("id") Long id) {
        rewardService.deleteReward(id);
        return ResponseEntity.noContent().build();
    }
}
