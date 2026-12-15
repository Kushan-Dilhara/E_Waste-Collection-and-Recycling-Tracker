package com.ewaste.trackingservice.service;

import com.ewaste.trackingservice.client.DeviceClient;
import com.ewaste.trackingservice.dto.CustodyEventRequest;
import com.ewaste.trackingservice.dto.CustodyEventResponse;
import com.ewaste.trackingservice.exception.BusinessRuleException;
import com.ewaste.trackingservice.exception.ResourceNotFoundException;
import com.ewaste.trackingservice.model.CustodyEvent;
import com.ewaste.trackingservice.model.CustodyStage;
import com.ewaste.trackingservice.repository.CustodyEventRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Custody Events
@Service
@Transactional
public class TrackingServiceImpl implements TrackingService {

    private final CustodyEventRepository eventRepository;

    // Section 4: Device Check
    private final DeviceClient deviceClient;

    public TrackingServiceImpl(CustodyEventRepository eventRepository, DeviceClient deviceClient) {
        this.eventRepository = eventRepository;
        this.deviceClient = deviceClient;
    }

    @Override
    public CustodyEventResponse recordEvent(CustodyEventRequest request) {
        checkDeviceExists(request.deviceId());
        checkStageOrder(request.deviceId(), request.stage());

        CustodyEvent event = new CustodyEvent(
                request.deviceId(),
                request.stage(),
                request.handledBy(),
                request.location(),
                request.note());

        return CustodyEventResponse.from(eventRepository.save(event));
    }

    @Override
    @Transactional(readOnly = true)
    public CustodyEventResponse getEventById(Long id) {
        return CustodyEventResponse.from(findEventOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustodyEventResponse> getEvents(Long deviceId) {
        List<CustodyEvent> events = deviceId != null
                ? eventRepository.findByDeviceIdOrderByIdAsc(deviceId)
                : eventRepository.findAll();

        return events.stream().map(CustodyEventResponse::from).toList();
    }

    @Override
    public CustodyEventResponse updateEvent(Long id, CustodyEventRequest request) {
        CustodyEvent event = findEventOrThrow(id);

        // Section 3: Custody Chain Order
        if (!event.getDeviceId().equals(request.deviceId()) || event.getStage() != request.stage()) {
            throw new BusinessRuleException("The device and stage of a recorded event cannot be changed. "
                    + "Record a new event instead");
        }

        event.updateDetails(request.handledBy(), request.location(), request.note());
        return CustodyEventResponse.from(eventRepository.saveAndFlush(event));
    }

    @Override
    public void deleteEvent(Long id) {
        CustodyEvent event = findEventOrThrow(id);
        eventRepository.delete(event);
    }

    // Section 3: Custody Chain Order
    private void checkStageOrder(Long deviceId, CustodyStage newStage) {
        CustodyStage lastStage = eventRepository.findTopByDeviceIdOrderByIdDesc(deviceId)
                .map(CustodyEvent::getStage)
                .orElse(null);

        if (!newStage.canFollow(lastStage)) {
            String last = lastStage == null ? "no events yet" : "last stage " + lastStage;
            throw new BusinessRuleException("Device " + deviceId + " cannot move to " + newStage + " (" + last
                    + "). The order is COLLECTED_FROM_USER, IN_TRANSIT, AT_FACILITY, RECYCLED");
        }
    }

    // Section 4: Device Check
    private void checkDeviceExists(Long deviceId) {
        try {
            deviceClient.getDeviceById(deviceId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException("Device", deviceId);
        }
    }

    private CustodyEvent findEventOrThrow(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Custody event", id));
    }
}
