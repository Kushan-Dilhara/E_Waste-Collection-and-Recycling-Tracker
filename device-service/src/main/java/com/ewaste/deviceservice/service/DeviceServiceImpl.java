package com.ewaste.deviceservice.service;

import com.ewaste.deviceservice.dto.DeviceRequest;
import com.ewaste.deviceservice.dto.DeviceResponse;
import com.ewaste.deviceservice.exception.BusinessRuleException;
import com.ewaste.deviceservice.exception.ResourceNotFoundException;
import com.ewaste.deviceservice.model.Device;
import com.ewaste.deviceservice.model.DeviceStatus;
import com.ewaste.deviceservice.model.DeviceType;
import com.ewaste.deviceservice.repository.DeviceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Device Registry
@Service
@Transactional
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public DeviceResponse createDevice(DeviceRequest request) {
        Device device = new Device(
                request.ownerId(),
                request.deviceType(),
                request.brand(),
                request.model(),
                request.weightKg(),
                request.condition(),
                request.containsPersonalData());

        return DeviceResponse.from(deviceRepository.save(device));
    }

    @Override
    @Transactional(readOnly = true)
    public DeviceResponse getDeviceById(Long id) {
        return DeviceResponse.from(findDeviceOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponse> getDevices(DeviceType type, Long ownerId) {
        List<Device> devices;
        if (type != null && ownerId != null) {
            devices = deviceRepository.findByDeviceTypeAndOwnerId(type, ownerId);
        } else if (type != null) {
            devices = deviceRepository.findByDeviceType(type);
        } else if (ownerId != null) {
            devices = deviceRepository.findByOwnerId(ownerId);
        } else {
            devices = deviceRepository.findAll();
        }

        return devices.stream().map(DeviceResponse::from).toList();
    }

    @Override
    public DeviceResponse updateDevice(Long id, DeviceRequest request) {
        Device device = findDeviceOrThrow(id);

        device.updateDetails(
                request.ownerId(),
                request.deviceType(),
                request.brand(),
                request.model(),
                request.weightKg(),
                request.condition(),
                request.containsPersonalData());

        return DeviceResponse.from(deviceRepository.saveAndFlush(device));
    }

    @Override
    public void deleteDevice(Long id) {
        Device device = findDeviceOrThrow(id);

        // Section 3: Device Status Rules
        if (device.getStatus() != DeviceStatus.REGISTERED) {
            throw new BusinessRuleException("Device " + id + " is " + device.getStatus()
                    + " and can only be deleted while it is REGISTERED");
        }
        deviceRepository.delete(device);
    }

    // Section 3: Device Status Rules
    @Override
    public DeviceResponse changeStatus(Long id, DeviceStatus newStatus) {
        Device device = findDeviceOrThrow(id);

        if (!device.getStatus().canMoveTo(newStatus)) {
            throw new BusinessRuleException("Device " + id + " cannot move from " + device.getStatus()
                    + " to " + newStatus + ". The order is REGISTERED, COLLECTED, RECYCLED");
        }

        device.changeStatus(newStatus);
        return DeviceResponse.from(deviceRepository.saveAndFlush(device));
    }

    private Device findDeviceOrThrow(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device", id));
    }
}
