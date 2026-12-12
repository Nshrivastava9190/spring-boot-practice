package com.nishank.inventory_service.service;

import com.nishank.inventory_service.dto.InventoryRequest;
import com.nishank.inventory_service.dto.SeatReservationRequest;
import com.nishank.inventory_service.dto.SeatReleaseRequest;
import com.nishank.inventory_service.entity.SeatInventory;
import com.nishank.inventory_service.repository.SeatInventoryRepository;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class InventoryService {

    private final SeatInventoryRepository repository;

    InventoryService(SeatInventoryRepository repository){
        this.repository = repository;
    }

    public SeatInventory createInventory(
            InventoryRequest request) {

        SeatInventory inventory =
                new SeatInventory();

        inventory.setTrainId(
                request.trainId());

        inventory.setTotalSeats(
                request.totalSeats());

        inventory.setAvailableSeats(
                request.availableSeats());

        return repository.save(inventory);
    }

    @Transactional
    public SeatInventory reserveSeats(
        SeatReservationRequest request) {

    SeatInventory inventory =
            repository.findById(
                    request.trainId())
                    .orElseThrow();

    if (inventory.getAvailableSeats()
            < request.seatCount()) {

        throw new RuntimeException(
                "Not enough seats available");
    }

    inventory.setAvailableSeats(
            inventory.getAvailableSeats()
                    - request.seatCount());

    return repository.save(inventory);
}

public SeatInventory getInventory(
        Long trainId) {

    return repository.findById(trainId)
            .orElseThrow();
}

@Transactional
public SeatInventory releaseSeats(
        SeatReleaseRequest request) {

    SeatInventory inventory =
            repository.findById(
                    request.trainId())
                    .orElseThrow();

    inventory.setAvailableSeats(
            inventory.getAvailableSeats()
                    + request.seatCount());

    return repository.save(inventory);
}
}