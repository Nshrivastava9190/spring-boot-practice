package com.nishank.inventory_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_inventory")
public class SeatInventory {

    @Id
    private Long trainId;

    private Integer totalSeats;

    private Integer availableSeats;

    @Version
    private Long version;

    public SeatInventory() {
    }

    public Long getTrainId() {
        return trainId;
    }

    public void setTrainId(Long trainId) {
        this.trainId = trainId;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}