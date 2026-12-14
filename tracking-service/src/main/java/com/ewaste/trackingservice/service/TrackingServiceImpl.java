package com.ewaste.trackingservice.service;

import com.ewaste.trackingservice.dto.CustodyEventRequest;
import com.ewaste.trackingservice.dto.CustodyEventResponse;
import com.ewaste.trackingservice.exception.ResourceNotFoundException;
import com.ewaste.trackingservice.model.CustodyEvent;
import com.ewaste.trackingservice.repository.CustodyEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Custody Events
@Service
@Transactional
public class TrackingServiceImpl implements TrackingService {

    private final CustodyEventRepository eventRepository;

    public TrackingServiceImpl(CustodyEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public CustodyEventResponse recordEvent(CustodyEventRequest request) {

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

        event.updateDetails(request.handledBy(), request.location(), request.note());
        return CustodyEventResponse.from(eventRepository.saveAndFlush(event));
    }

    @Override
    public void deleteEvent(Long id) {
        CustodyEvent event = findEventOrThrow(id);
        eventRepository.delete(event);
    }

    private CustodyEvent findEventOrThrow(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Custody event", id));
    }
}
