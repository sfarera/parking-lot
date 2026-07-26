package com.design.parkinglot.models;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Getter
@SuperBuilder
public class ParkingLot extends BaseModel {
    private String name;
    private String address;
    private List<ParkingFloor> floors = new ArrayList<>();//always initialise your collections
    private List<Gate> entryGates = new ArrayList<>();
    private List<Gate> exitGates = new ArrayList<>();
    private DisplayBoard displayBoard;


}
