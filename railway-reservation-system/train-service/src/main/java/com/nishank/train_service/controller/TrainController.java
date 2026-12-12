package com.nishank.train_service.controller;

import com.nishank.train_service.dto.TrainRequest;
import com.nishank.train_service.entity.Train;
import com.nishank.train_service.services.TrainService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/trains")
public class TrainController {

    private final TrainService service;

    public TrainController(
            TrainService service) {

        this.service = service;
    }

    @PostMapping
    public Train create(
            @RequestBody TrainRequest request) {

        return service.createTrain(
                request);
    }

    @GetMapping("/search")
    public List<Train> search(
            @RequestParam String source,
            @RequestParam String destination) {

        return service.search(
                source,
                destination);
    }

    @GetMapping("/health")
    public String health() {

        return "Train Service Running";
    }

    @GetMapping
public List<Train> getAll() {

    return service.getAll();
}
}