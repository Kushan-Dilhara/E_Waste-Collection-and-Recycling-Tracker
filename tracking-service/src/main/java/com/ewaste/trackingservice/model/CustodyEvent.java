package com.ewaste.trackingservice.model;

import com.ewaste.trackingservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

// Section 1: Custody Events
@Entity
@Table(name = "custody_events")
public class CustodyEvent extends BaseEntity {

    @Column(nullable = false)
    private Long deviceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private CustodyStage stage;

    @Column(nullable = false, length = 100)
    private String handledBy;

    @Column(nullable = false, length = 100)
    private String location;

    @Column(length = 255)
    private String note;

    protected CustodyEvent() {
    }

    public CustodyEvent(Long deviceId, CustodyStage stage, String handledBy, String location, String note) {
        this.deviceId = deviceId;
        this.stage = stage;
        updateDetails(handledBy, location, note);
    }

    public void updateDetails(String handledBy, String location, String note) {
        this.handledBy = handledBy.trim();
        this.location = location.trim();
        this.note = note == null ? null : note.trim();
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public CustodyStage getStage() {
        return stage;
    }

    public String getHandledBy() {
        return handledBy;
    }

    public String getLocation() {
        return location;
    }

    public String getNote() {
        return note;
    }
}
