package com.ewaste.deviceservice.repository;

import com.ewaste.deviceservice.model.Device;
import com.ewaste.deviceservice.model.DeviceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Section 1: Device Registry
@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    List<Device> findByDeviceType(DeviceType deviceType);

    List<Device> findByOwnerId(Long ownerId);

    List<Device> findByDeviceTypeAndOwnerId(DeviceType deviceType, Long ownerId);
}
