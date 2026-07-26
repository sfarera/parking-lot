package com.design.parkinglot.services;

import com.design.parkinglot.models.ParkingLot;
import com.design.parkinglot.repositories.ParkingLotRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ParkingLotService {

    private ParkingLotRepository repository;
    public ParkingLot create(ParkingLot parkingLot) {
    return repository.save(parkingLot);
    }
}
