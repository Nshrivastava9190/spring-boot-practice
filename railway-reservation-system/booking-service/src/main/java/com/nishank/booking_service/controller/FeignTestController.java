package com.nishank.booking_service.controller;

import com.nishank.booking_service.client.InventoryClient;
import com.nishank.booking_service.dto.InventoryResponse;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/test")
public class FeignTestController {

    private final InventoryClient client;

    public FeignTestController(
            InventoryClient client) {

        this.client = client;
    }

    @GetMapping("/{trainId}")
    public InventoryResponse test(
            @PathVariable Long trainId) {

        return client.getInventory(
                trainId);
    }
}