package com.nishank.train_service.services;

import com.nishank.train_service.dto.TrainRequest;
import com.nishank.train_service.entity.Train;
import com.nishank.train_service.repository.TrainRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {

    private final TrainRepository repository;

    public TrainService(
            TrainRepository repository) {

        this.repository = repository;
    }

    public Train createTrain(
            TrainRequest request) {

        Train train = new Train();

        train.setTrainNumber(
                request.trainNumber());

        train.setTrainName(
                request.trainName());

        train.setSource(
                request.source());

        train.setDestination(
                request.destination());

        train.setTotalSeats(
                request.totalSeats());

        return repository.save(train);
    }

    public List<Train> search(
            String source,
            String destination) {

        return repository
                .findBySourceAndDestination(
                        source,
                        destination);
    }

    public List<Train> getAll() {

    return repository.findAll();
}
}