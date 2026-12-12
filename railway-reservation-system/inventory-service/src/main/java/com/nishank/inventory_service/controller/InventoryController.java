package com.nishank.inventory_service.controller;

import com.nishank.inventory_service.dto.InventoryRequest;
import com.nishank.inventory_service.dto.SeatReleaseRequest;
import com.nishank.inventory_service.entity.SeatInventory;
import com.nishank.inventory_service.service.InventoryService;
import com.nishank.inventory_service.dto.SeatReservationRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(
           InventoryService service) {

       this.service = service;
    }

   @PostMapping
    public SeatInventory create(
            @RequestBody InventoryRequest request) {

      return service.createInventory(
                request);
    }
    @GetMapping("/health")
    public String health() {

        return "Inventory Service Running";
   }

   @PostMapping("/reserve")
public SeatInventory reserveSeats(
        @RequestBody SeatReservationRequest request) {
        return service.reserveSeats(request);
}

@GetMapping("/{trainId}")
public SeatInventory getInventory(
        @PathVariable Long trainId) {

    return service.getInventory(trainId);
}

@PostMapping("/release")
public SeatInventory releaseSeats(
        @RequestBody
        SeatReleaseRequest request) {

    return service.releaseSeats(
            request);
}
}