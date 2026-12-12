package com.nishank.booking_service.client;

import com.nishank.booking_service.dto.InventoryResponse;
import com.nishank.booking_service.dto.SeatReservationRequest;
import com.nishank.booking_service.dto.SeatReleaseRequest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service",
             url  = "http://localhost:8082")
public interface InventoryClient {

   @GetMapping("/inventory/{trainId}")
    InventoryResponse getInventory(
            @PathVariable Long trainId);

    @PostMapping("/inventory/reserve")
    InventoryResponse reserveSeats(
            @RequestBody
            SeatReservationRequest request);

  @PostMapping("/inventory/release")
InventoryResponse releaseSeats(
        @RequestBody
        SeatReleaseRequest request);
}