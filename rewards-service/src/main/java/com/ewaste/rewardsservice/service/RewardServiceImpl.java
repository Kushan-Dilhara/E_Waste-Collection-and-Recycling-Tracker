package com.ewaste.rewardsservice.service;

import com.ewaste.rewardsservice.dto.RewardRequest;
import com.ewaste.rewardsservice.dto.RewardResponse;
import com.ewaste.rewardsservice.exception.DuplicateResourceException;
import com.ewaste.rewardsservice.exception.ResourceNotFoundException;
import com.ewaste.rewardsservice.model.RewardClaim;
import com.ewaste.rewardsservice.repository.RewardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Reward Claims
@Service
@Transactional
public class RewardServiceImpl implements RewardService {

    private final RewardRepository rewardRepository;

    public RewardServiceImpl(RewardRepository rewardRepository) {
        this.rewardRepository = rewardRepository;
    }

    @Override
    public RewardResponse createReward(RewardRequest request) {
        // Section 3: One Reward Per Device
        if (rewardRepository.existsByDeviceId(request.deviceId())) {
            throw new DuplicateResourceException("Device " + request.deviceId() + " has already been rewarded");
        }

        RewardClaim claim = new RewardClaim(
                request.userId(),
                request.deviceId(),
                request.deviceType(),
                request.weightKg());

        return RewardResponse.from(rewardRepository.save(claim));
    }

    @Override
    @Transactional(readOnly = true)
    public RewardResponse getRewardById(Long id) {
        return RewardResponse.from(findClaimOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RewardResponse> getRewards(Long userId) {
        List<RewardClaim> claims = userId != null
                ? rewardRepository.findByUserId(userId)
                : rewardRepository.findAll();

        return claims.stream().map(RewardResponse::from).toList();
    }

    @Override
    public RewardResponse updateReward(Long id, RewardRequest request) {
        RewardClaim claim = findClaimOrThrow(id);

        // Section 3: One Reward Per Device
        if (rewardRepository.existsByDeviceIdAndIdNot(request.deviceId(), id)) {
            throw new DuplicateResourceException("Device " + request.deviceId() + " has already been rewarded");
        }

        claim.updateDetails(request.userId(), request.deviceId(), request.deviceType(), request.weightKg());
        return RewardResponse.from(rewardRepository.saveAndFlush(claim));
    }

    @Override
    public void deleteReward(Long id) {
        RewardClaim claim = findClaimOrThrow(id);
        rewardRepository.delete(claim);
    }

    private RewardClaim findClaimOrThrow(Long id) {
        return rewardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reward", id));
    }
}
