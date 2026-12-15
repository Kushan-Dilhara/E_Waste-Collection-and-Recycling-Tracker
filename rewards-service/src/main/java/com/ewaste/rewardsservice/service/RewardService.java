package com.ewaste.rewardsservice.service;

import com.ewaste.rewardsservice.dto.RewardRequest;
import com.ewaste.rewardsservice.dto.RewardResponse;

import java.util.List;

// Section 1: Reward Claims
public interface RewardService {

    RewardResponse createReward(RewardRequest request);

    RewardResponse getRewardById(Long id);

    List<RewardResponse> getRewards(Long userId);

    RewardResponse updateReward(Long id, RewardRequest request);

    void deleteReward(Long id);
}
