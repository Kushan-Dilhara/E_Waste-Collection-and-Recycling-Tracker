package com.ewaste.rewardsservice.service;

import com.ewaste.rewardsservice.client.DeviceClient;
import com.ewaste.rewardsservice.client.DeviceDTO;
import com.ewaste.rewardsservice.dto.RewardRequest;
import com.ewaste.rewardsservice.dto.RewardResponse;
import com.ewaste.rewardsservice.exception.BusinessRuleException;
import com.ewaste.rewardsservice.exception.DuplicateResourceException;
import com.ewaste.rewardsservice.exception.ResourceNotFoundException;
import com.ewaste.rewardsservice.model.RewardClaim;
import com.ewaste.rewardsservice.repository.RewardRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Reward Claims
@Service
@Transactional
public class RewardServiceImpl implements RewardService {

    private final RewardRepository rewardRepository;

    // Section 4: Device Ownership Check
    private final DeviceClient deviceClient;

    public RewardServiceImpl(RewardRepository rewardRepository, DeviceClient deviceClient) {
        this.rewardRepository = rewardRepository;
        this.deviceClient = deviceClient;
    }

    @Override
    public RewardResponse createReward(RewardRequest request) {
        checkDeviceBelongsToUser(request.deviceId(), request.userId());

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
        checkDeviceBelongsToUser(request.deviceId(), request.userId());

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

    // Section 4: Device Ownership Check
    private void checkDeviceBelongsToUser(Long deviceId, Long userId) {
        DeviceDTO device;
        try {
            device = deviceClient.getDeviceById(deviceId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException("Device", deviceId);
        }

        if (!device.ownerId().equals(userId)) {
            throw new BusinessRuleException("Device " + deviceId + " does not belong to user " + userId);
        }
    }

    private RewardClaim findClaimOrThrow(Long id) {
        return rewardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reward", id));
    }
}
