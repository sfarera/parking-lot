package com.design.parkinglot.controller;

import com.design.parkinglot.dtos.CreateParkingLotRequest;
import com.design.parkinglot.models.ParkingLot;
import com.design.parkinglot.services.ParkingLotService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

//Step 1 : Add rest controller annotation
@AllArgsConstructor
@RestController  // for spring to know this is a controller class
@RequestMapping ("/api/v1/parking-lot")//Step 2 : Map all the requests for This URL to This controller
public class ParkingLotController {

    private ParkingLotService parkingLotService;
    // Create a parking lot
    // POST

    // 1. Request validation
    // 2. Data transformation
    @PostMapping
    public ParkingLot createParkingLot(@RequestBody CreateParkingLotRequest request) {
        validate(request);
        ParkingLot parkingLot = transform(request);
        return parkingLotService.create(parkingLot);
    }

    private void validate(CreateParkingLotRequest request) {
        if (request.getNumberOfFloors() == null) {
            throw new RuntimeException("Invalid number of floors");
        }
    }

    private ParkingLot transform(CreateParkingLotRequest request) {
        return request.toParkingLot();
    }
}