package com.design.parkinglot.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@SuperBuilder
@Getter
public class ParkingFloor extends BaseModel {

    private Integer floorNumber;
    private List<ParkingSpot> parkingSpots = new ArrayList<>();
    private DisplayBoard diaplayBoard;
    private PaymentCounter paymentCounter;

}

