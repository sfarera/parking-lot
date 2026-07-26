package com.design.parkinglot.models;

import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@SuperBuilder
public class DisplayBoard extends BaseModel {
    private Date date;
    private List<ParkingSpot> spots = new ArrayList<>();
}
