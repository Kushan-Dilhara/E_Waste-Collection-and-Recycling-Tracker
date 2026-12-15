package com.ewaste.trackingservice.service;

import com.ewaste.trackingservice.dto.CustodyEventRequest;
import com.ewaste.trackingservice.dto.CustodyEventResponse;

import java.util.List;

// Section 1: Custody Events
public interface TrackingService {

    CustodyEventResponse recordEvent(CustodyEventRequest request);

    CustodyEventResponse getEventById(Long id);

    List<CustodyEventResponse> getEvents(Long deviceId);

    CustodyEventResponse updateEvent(Long id, CustodyEventRequest request);

    void deleteEvent(Long id);
}
