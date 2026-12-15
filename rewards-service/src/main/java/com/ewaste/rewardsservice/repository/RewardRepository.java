package com.ewaste.rewardsservice.repository;

import com.ewaste.rewardsservice.model.RewardClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Section 1: Reward Claims
@Repository
public interface RewardRepository extends JpaRepository<RewardClaim, Long> {

    List<RewardClaim> findByUserId(Long userId);

    // Section 3: One Reward Per Device
    boolean existsByDeviceId(Long deviceId);

    boolean existsByDeviceIdAndIdNot(Long deviceId, Long id);
}
